package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.nita.exception.NitaIllegalArgumentException;
import java.lang.ref.WeakReference;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ZZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZZ extends ContextThemeWrapper {
    public WeakReference<Context> LIZ;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Context context;
        Resources resources;
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference != null && (context = weakReference.get()) != null && (resources = context.getResources()) != null) {
            return resources;
        }
        Resources resources2 = super.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources2, "super.getResources()");
        return resources2;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        Context context;
        Resources resources;
        AssetManager assets;
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference != null && (context = weakReference.get()) != null && (resources = context.getResources()) != null && (assets = resources.getAssets()) != null) {
            return assets;
        }
        AssetManager assets2 = super.getAssets();
        Intrinsics.checkExpressionValueIsNotNull(assets2, "super.getAssets()");
        return assets2;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return super.getSystemService(str);
    }

    public C12ZZ(Context context) {
        super(context, 0);
        this.LIZ = new WeakReference<>(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        Context context;
        WeakReference<Context> weakReference = this.LIZ;
        Context context2 = null;
        if (weakReference != null) {
            context2 = weakReference.get();
        }
        if (context2 instanceof Activity) {
            WeakReference<Context> weakReference2 = this.LIZ;
            if (weakReference2 != null && (context = weakReference2.get()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
        throw new NitaIllegalArgumentException();
    }

    public C12ZZ(Context context, int i) {
        super(context.getApplicationContext(), i);
        this.LIZ = new WeakReference<>(context);
    }
}
