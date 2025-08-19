package X;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1CLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2233141CLt {
    public final Object[] mConstructorArgs = new Object[2];
    public static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    public static final int[] sOnClickAttrs = {R.attr.onClick};
    public static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    public static final RenamedSimpleArrayMap<String, Constructor<? extends View>> sConstructorMap = new RenamedSimpleArrayMap<>();

    public View createView(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public C2233111CLq createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new C2233111CLq(context, attributeSet);
    }

    public AppCompatButton createButton(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    public AppCompatCheckBox createCheckBox(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    public C2233131CLs createCheckedTextView(Context context, AttributeSet attributeSet) {
        return new C2233131CLs(context, attributeSet);
    }

    public AppCompatEditText createEditText(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    public AppCompatImageButton createImageButton(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    public AppCompatImageView createImageView(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    public C2233121CLr createMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new C2233121CLr(context, attributeSet);
    }

    public AppCompatRadioButton createRadioButton(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0WNo] */
    public C826490WNo createRatingBar(final Context context, final AttributeSet attributeSet) {
        return new RatingBar(context, attributeSet) { // from class: X.0WNo
            public final C846020X0r a;

            @Override // android.widget.AbsSeekBar, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                        }
                    } catch (Exception unused) {
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                C1CIK.LIZ(getContext());
                C846020X0r c846020X0r = new C846020X0r(this);
                this.a = c846020X0r;
                c846020X0r.LIZ(attributeSet, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa6);
            }

            @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
            public final synchronized void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
                Bitmap bitmap = this.a.LIZIZ;
                if (bitmap != null) {
                    setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
                }
            }
        };
    }

    public AppCompatSeekBar createSeekBar(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    public AppCompatTextView createTextView(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    public C2233151CLu createToggleButton(Context context, AttributeSet attributeSet) {
        return new C2233151CLu(context, attributeSet);
    }

    public AppCompatSpinner createSpinner(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c7f);
    }

    private void checkOnClickListener(final View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && ViewCompat.hasOnClickListeners(view)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sOnClickAttrs);
            final String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(view, string) { // from class: X.0E4K
                    public final View a;
                    public final String b;
                    public Method c;
                    public Context d;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, C0E4K.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    {
                        this.a = view;
                        this.b = string;
                    }

                    public static void LIZ(C0E4K c0e4k, View view2) {
                        String strRelease;
                        Method method;
                        String simpleName = null;
                        if (c0e4k.c == null) {
                            for (Context context2 = c0e4k.a.getContext(); context2 != null; context2 = ((ContextWrapper) context2).getBaseContext()) {
                                try {
                                    if (!context2.isRestricted() && (method = context2.getClass().getMethod(c0e4k.b, View.class)) != null) {
                                        c0e4k.c = method;
                                        c0e4k.d = context2;
                                    }
                                } catch (NoSuchMethodException unused) {
                                }
                                if (!(context2 instanceof ContextWrapper)) {
                                    break;
                                }
                            }
                            int id = c0e4k.a.getId();
                            if (id == -1) {
                                strRelease = "";
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(" with id '");
                                sb.append(c0e4k.a.getContext().getResources().getResourceEntryName(id));
                                sb.append("'");
                                strRelease = StringBuilderCache.release(sb);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Could not find method ");
                            sb2.append(c0e4k.b);
                            sb2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                            sb2.append(c0e4k.a.getClass());
                            sb2.append(strRelease);
                            throw new IllegalStateException(StringBuilderCache.release(sb2));
                        }
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c0e4k.c, c0e4k.d, new Object[]{view2});
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(",2,");
                                    sb3.append(c0e4k.toString());
                                    sb3.append(',');
                                    if (view2 != null) {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb3.append(simpleName);
                                    sb3.append(',');
                                    sb3.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb3));
                                }
                            } catch (Exception unused2) {
                            }
                        } catch (IllegalAccessException e) {
                            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
                        } catch (InvocationTargetException e2) {
                            throw new IllegalStateException("Could not execute method for android:onClick", e2);
                        }
                    }
                });
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void verifyNotNull(View view, String str) {
        if (view != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" asked to inflate view for <");
        sb.append(str);
        sb.append(">, but returned null");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private View createViewByPrefix(Context context, String str, String str2) throws NoSuchMethodException, SecurityException {
        String strRelease;
        RenamedSimpleArrayMap<String, Constructor<? extends View>> renamedSimpleArrayMap = sConstructorMap;
        Constructor<? extends View> constructor = renamedSimpleArrayMap.get(str);
        if (constructor == null) {
            if (str2 == null) {
                strRelease = str;
            } else {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } catch (Exception unused) {
                    return null;
                }
            }
            constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease, false, context.getClassLoader()).asSubclass(View.class).getConstructor(sConstructorSignature);
            renamedSimpleArrayMap.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.mConstructorArgs);
    }

    private View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.mConstructorArgs;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 == str.indexOf(46)) {
                int i = 0;
                while (true) {
                    String[] strArr = sClassPrefixList;
                    if (i >= strArr.length) {
                        return null;
                    }
                    View viewCreateViewByPrefix = createViewByPrefix(context, str, strArr[i]);
                    if (viewCreateViewByPrefix == null) {
                        i++;
                    } else {
                        return viewCreateViewByPrefix;
                    }
                }
            } else {
                return createViewByPrefix(context, str, null);
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.mConstructorArgs;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    public static Context themifyContext(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.theme, R.attr.focusable, com.ss.android.ugc.aweme.R.attr.__res_0x7f0409ba, com.ss.android.ugc.aweme.R.attr.__res_0x7f0409bc, com.ss.android.ugc.aweme.R.attr.theme}, 0, 0);
        if (z) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        } else {
            resourceId = 0;
        }
        if (z2 && resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0 && (!(context instanceof ContextThemeWrapper) || ((ContextThemeWrapper) context).getThemeResId() != resourceId)) {
            return new ContextThemeWrapper(context, resourceId);
        }
        return context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View createView(android.view.View r3, java.lang.String r4, android.content.Context r5, android.util.AttributeSet r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2233141CLt.createView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet, boolean, boolean, boolean, boolean):android.view.View");
    }
}
