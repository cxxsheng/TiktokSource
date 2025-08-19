package com.bytedance.android.ec.core.bullet.widgets;

import X.C20805816Mz;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.bullet.utils.ECBulletDelegateAdapter;
import com.bytedance.android.ec.core.bullet.utils.ECBulletUriBuilder;
import com.bytedance.android.ec.core.hybrid.events.CloseBulletBottomDialogEvent;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public abstract class ECBulletBaseDialog extends DialogFragment {
    public static final C20805816Mz Companion = new Object() { // from class: X.16Mz
    };
    public boolean isFullScreen;
    public String mBid;
    public boolean mClickable;
    public boolean mHasDim;
    public String mInitData;
    public IKitViewService mKitView;
    public BulletContainerView mLynxView;
    public View mRootView;
    public Uri mUri;
    public int preferredHeight;
    public int preferredWidth;
    public String mBgColor = "";
    public String mAnimation = "default";

    public abstract int getLayoutId();

    public abstract int gravityType();

    public final String getMInitData() {
        return this.mInitData;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public final String getMBid() {
        String str = this.mBid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBid");
        return null;
    }

    public final Uri getMUri() {
        Uri uri = this.mUri;
        if (uri != null) {
            return uri;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mUri");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        BulletContainerView bulletContainerView = this.mLynxView;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLynxView");
            bulletContainerView = null;
        }
        bulletContainerView.release();
    }

    private final void initView() {
        if (this.mBid != null) {
            BulletContainerView bulletContainerView = this.mLynxView;
            BulletContainerView bulletContainerView2 = null;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLynxView");
                bulletContainerView = null;
            }
            bulletContainerView.bind(getMBid());
            Uri mUri = getMUri();
            Bundle bundleCreateLynxBundle = createLynxBundle(this.mInitData);
            BulletContainerView bulletContainerView3 = this.mLynxView;
            if (bulletContainerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLynxView");
            } else {
                bulletContainerView2 = bulletContainerView3;
            }
            ECBulletUriBuilder eCBulletUriBuilder = ECBulletUriBuilder.INSTANCE;
            String string = mUri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            bulletContainerView2.loadUri(eCBulletUriBuilder.oldToNew(string), bundleCreateLynxBundle, new ECBulletDelegateAdapter() { // from class: X.16My
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadUriSuccess(uri, iKitViewService);
                    this.a.mKitView = iKitViewService;
                }
            });
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private final void setDialogStyle() {
        Window window;
        float f;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(this.mClickable);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = this.preferredWidth;
            if (i > 0) {
                attributes.width = i;
            } else {
                attributes.width = -1;
            }
            if (this.isFullScreen) {
                attributes.height = -1;
            } else {
                int i2 = this.preferredHeight;
                if (i2 > 0) {
                    attributes.height = i2;
                } else {
                    attributes.height = -2;
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
            window.setGravity(gravityType());
            if (this.mHasDim) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            window.setDimAmount(f);
            int i3 = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
            String str = this.mAnimation;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        i3 = R.style.__res_0x7f1200f6;
                        break;
                    }
                    break;
                case -1289167206:
                    if (str.equals("expand")) {
                        i3 = R.style.__res_0x7f120239;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        i3 = R.style.__res_0x7f12000b;
                        break;
                    }
                    break;
                case 109526449:
                    if (str.equals("slide")) {
                        i3 = R.style.__res_0x7f1202e8;
                        break;
                    }
                    break;
            }
            window.setWindowAnimations(i3);
        }
    }

    public final void setFullScreen(boolean z) {
        this.isFullScreen = z;
    }

    public final void setMInitData(String str) {
        this.mInitData = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    public final void setMBid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mBid = str;
    }

    public final void setMUri(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.mUri = uri;
    }

    private final Bundle createLynxBundle(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("initial_data", str);
        return bundle;
    }

    @Override // androidx.fragment.app.DialogFragment
    public ECBulletCompatDialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (!(activity instanceof Context)) {
            activity = null;
        }
        return new ECBulletCompatDialog(activity);
    }

    @Subscribe
    public final void onCloseBulletBottomDialogEvent(CloseBulletBottomDialogEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        BulletContainerView bulletContainerView = this.mLynxView;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLynxView");
            bulletContainerView = null;
        }
        if (Intrinsics.areEqual(str, bulletContainerView.getSessionId())) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.preferredHeight = arguments.getInt("height");
            this.preferredWidth = arguments.getInt("width");
            String string = arguments.getString("bg_color", "#00ffffff");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.mBgColor = string;
            String string2 = arguments.getString("animation", "bottom");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.mAnimation = string2;
            this.mClickable = arguments.getBoolean("clickable");
            this.mHasDim = arguments.getBoolean("has_dim");
            setDialogStyle();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), getLayoutId(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x_u_res_0x7f0a9e46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mLynxView = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        initView();
        View view = this.mRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return view;
    }
}
