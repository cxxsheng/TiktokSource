package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QR2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR2 extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final Function0<Unit> b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QR2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        FragmentManager supportFragmentManager;
        String stringExtra;
        super.onActivityCreated(bundle);
        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
        Fragment fragment = (Fragment) this.a.LJIILIIL(null, Fragment.class);
        if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            supportFragmentManager = fragmentActivityLJ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        C194921117s c194921117s = C194921117s.LIZIZ;
        String enterFrom = ((ShortVideoContext) this.c.getValue(this, d[0])).getEditReportModel().getEnterFrom();
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("moment_popup", "close_friends_moment_popup");
        Intent intent = fragmentActivityLJ.getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("highlight_cf_uid")) != null) {
            closeFriendsInviteDialogConfig.setHighLightUid(stringExtra);
        }
        c194921117s.LJIILLIIL(supportFragmentManager, enterFrom, closeFriendsInviteDialogConfig, this.b);
    }

    public C0QR2(ObjectContainer diContainer, Function0<Unit> onDismissRequest) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        this.a = diContainer;
        this.b = onDismissRequest;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        return new View(container.getContext());
    }
}
