package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ZY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZY extends ContextThemeWrapper {
    public WeakReference<Context> LIZ;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Context context;
        Resources resources;
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference == null || (context = weakReference.get()) == null || (resources = context.getResources()) == null) {
            Resources resources2 = super.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "super.getResources()");
            return resources2;
        }
        return resources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        Context context;
        Resources resources;
        AssetManager assets;
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference == null || (context = weakReference.get()) == null || (resources = context.getResources()) == null || (assets = resources.getAssets()) == null) {
            AssetManager assets2 = super.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets2, "super.getAssets()");
            return assets2;
        }
        return assets;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return super.getSystemService(name);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12ZY(Context base) {
        super(base, 0);
        Intrinsics.checkNotNullParameter(base, "base");
        this.LIZ = new WeakReference<>(base);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        Context context;
        WeakReference<Context> weakReference = this.LIZ;
        Context context2 = null;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            WeakReference<Context> weakReference2 = this.LIZ;
            if (weakReference2 != null) {
                context2 = weakReference2.get();
            }
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context2, intent);
            return;
        }
        throw new RuntimeException();
    }
}
