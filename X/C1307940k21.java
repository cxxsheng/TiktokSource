package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k21, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307940k21 {
    public static final void LIZ(SmartAvatarImageView smartAvatarImageView, C2226908hE c2226908hE) {
        int i;
        if (TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f085d4f;
        } else {
            i = R.drawable.__res_0x7f085d50;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.placeholder(i);
        lightenImageRequestBuilderLoad.LJIJI = i;
        lightenImageRequestBuilderLoad.callerId("loadImg");
        lightenImageRequestBuilderLoad.into(smartAvatarImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public static final void LIZIZ(final SmartAvatarImageView smartAvatarImageView, LifecycleOwner lifecycleOwner, final Function1<? super TeenUserSelf, ? extends C2226908hE> pathSelector) {
        final AbstractC1307960k23 abstractC1307960k23;
        LifecycleObserver lifecycleObserver;
        Intrinsics.checkNotNullParameter(smartAvatarImageView, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pathSelector, "pathSelector");
        Object tag = smartAvatarImageView.getTag(R.id.zw7);
        if (!(tag instanceof AbstractC1307960k23) || (abstractC1307960k23 = (AbstractC1307960k23) tag) == null) {
            abstractC1307960k23 = new AbstractC1307960k23() { // from class: X.0k20
                @Override // X.AbstractC1307960k23
                public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
                    Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
                    Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
                    C2226908hE c2226908hEInvoke = pathSelector.invoke(newUserSelf);
                    if (Intrinsics.areEqual(oldUserSelf.getAvatarThumb(), c2226908hEInvoke)) {
                        return;
                    }
                    C1307940k21.LIZ(smartAvatarImageView, c2226908hEInvoke);
                }
            };
        }
        smartAvatarImageView.setTag(R.id.zw7, abstractC1307960k23);
        Object tag2 = smartAvatarImageView.getTag(R.id.zyx);
        if (!(tag2 instanceof LifecycleObserver) || (lifecycleObserver = (LifecycleObserver) tag2) == null) {
            lifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.0k22
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    C1305620jyH.LIZIZ.removeTeenAccountChangeListener(abstractC1307960k23);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                    TeenUserSelf teenUserCopy = c1305620jyH.getTeenUserCopy();
                    if (teenUserCopy == null) {
                        return;
                    }
                    C1307940k21.LIZ(smartAvatarImageView, pathSelector.invoke(teenUserCopy));
                    c1305620jyH.removeTeenAccountChangeListener(abstractC1307960k23);
                    c1305620jyH.addTeenAccountChangeListener(abstractC1307960k23);
                }
            };
        }
        smartAvatarImageView.setTag(R.id.zyx, lifecycleObserver);
        lifecycleOwner.getLifecycle().removeObserver(lifecycleObserver);
        lifecycleOwner.getLifecycle().addObserver(lifecycleObserver);
    }
}
