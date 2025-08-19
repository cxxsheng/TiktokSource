package X;

import O.O;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentFactory;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.SpecialEffectsController;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;

/* renamed from: X.1E8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class LayoutInflaterFactory2C2280771E8y implements LayoutInflater.Factory2 {
    public final FragmentManager a;

    public LayoutInflaterFactory2C2280771E8y(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        final C2280751E8w c2280751E8wCreateOrGetFragmentStateManager;
        int i;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.a);
        }
        Fragment fragmentInstantiate = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.name, R.attr.id, R.attr.tag});
        int id = 0;
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = Fragment.class.isAssignableFrom(FragmentFactory.LIZ(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                if (view != null) {
                    id = view.getId();
                }
                if (id == -1 && resourceId == -1 && string == null) {
                    new StringBuilder();
                    throw new IllegalArgumentException(O.C(attributeSet.getPositionDescription(), ": Must specify unique android:id, android:tag, or have a parent with an id for ", attributeValue));
                }
                if (resourceId != -1) {
                    fragmentInstantiate = this.a.findFragmentById(resourceId);
                }
                if (fragmentInstantiate == null && string != null) {
                    fragmentInstantiate = this.a.findFragmentByTag(string);
                }
                if (fragmentInstantiate == null && id != -1) {
                    fragmentInstantiate = this.a.findFragmentById(id);
                }
                if (fragmentInstantiate == null) {
                    fragmentInstantiate = this.a.getFragmentFactory().instantiate(context.getClassLoader(), attributeValue);
                    fragmentInstantiate.mFromLayout = true;
                    if (resourceId != 0) {
                        i = resourceId;
                    } else {
                        i = id;
                    }
                    fragmentInstantiate.mFragmentId = i;
                    fragmentInstantiate.mContainerId = id;
                    fragmentInstantiate.mTag = string;
                    fragmentInstantiate.mInLayout = true;
                    FragmentManager fragmentManager = this.a;
                    fragmentInstantiate.mFragmentManager = fragmentManager;
                    fragmentInstantiate.mHost = fragmentManager.getHost();
                    fragmentInstantiate.onInflate(this.a.getHost().b, attributeSet, fragmentInstantiate.mSavedFragmentState);
                    c2280751E8wCreateOrGetFragmentStateManager = this.a.addFragment(fragmentInstantiate);
                    FragmentManager.isLoggingEnabled(2);
                } else if (!fragmentInstantiate.mInLayout) {
                    fragmentInstantiate.mInLayout = true;
                    FragmentManager fragmentManager2 = this.a;
                    fragmentInstantiate.mFragmentManager = fragmentManager2;
                    fragmentInstantiate.mHost = fragmentManager2.getHost();
                    fragmentInstantiate.onInflate(this.a.getHost().b, attributeSet, fragmentInstantiate.mSavedFragmentState);
                    c2280751E8wCreateOrGetFragmentStateManager = this.a.createOrGetFragmentStateManager(fragmentInstantiate);
                    FragmentManager.isLoggingEnabled(2);
                } else {
                    new StringBuilder();
                    throw new IllegalArgumentException(O.C(attributeSet.getPositionDescription(), ": Duplicate id 0x", Integer.toHexString(resourceId), ", tag ", string, ", or parent id 0x", Integer.toHexString(id), " with another fragment for ", attributeValue));
                }
                fragmentInstantiate.mContainer = (ViewGroup) view;
                c2280751E8wCreateOrGetFragmentStateManager.LJIIJJI();
                c2280751E8wCreateOrGetFragmentStateManager.LJIIJ();
                View view2 = fragmentInstantiate.mView;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                        SceneContextHookUtil.setViewInvokePoint(view2, "androidx.fragment.app.FragmentLayoutInflaterFactory.onCreateView()");
                    }
                    if (fragmentInstantiate.mView.getTag() == null) {
                        fragmentInstantiate.mView.setTag(string);
                    }
                    fragmentInstantiate.mView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1E9C
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view3) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view3) {
                            C2280751E8w c2280751E8w = c2280751E8wCreateOrGetFragmentStateManager;
                            Fragment fragment = c2280751E8w.LIZJ;
                            c2280751E8w.LJIIJJI();
                            SpecialEffectsController.LJFF((ViewGroup) fragment.mView.getParent(), this.b.a).LJ();
                        }
                    });
                    return fragmentInstantiate.mView;
                }
                throw new IllegalStateException(O.C("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }
}
