package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19352810gl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final C19353010gn params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final Context context = params.LIZ;
        final TokenCert tokenCert = params.LIZIZ;
        final C1146020for c1146020for = params.LIZJ;
        ContactPermissionDelegate contactPermissionDelegate = ContactPermissionDelegate.LIZ;
        InterfaceC19355710hE interfaceC19355710hE = new InterfaceC19355710hE() { // from class: X.10gm
            @Override // X.InterfaceC19355710hE
            public final void LIZIZ() {
                C19352810gl.LIZIZ(params, false);
            }

            @Override // X.InterfaceC19355710hE
            public final void onNoPermission() {
                Activity activity;
                Context context2 = context;
                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                    ContactPermissionDelegate contactPermissionDelegate2 = ContactPermissionDelegate.LIZ;
                    C0W32 c0w32 = new C0W32(activity, tokenCert, c1146020for);
                    final C19353010gn c19353010gn = params;
                    c0w32.LJ = new InterfaceC19353310gq() { // from class: X.10go
                        @Override // X.InterfaceC19353310gq
                        public final void onSuccess() {
                            C19352810gl.LIZIZ(c19353010gn, true);
                        }

                        @Override // X.InterfaceC19353310gq
                        public final void onFail() {
                            InterfaceC19353310gq interfaceC19353310gq = c19353010gn.LIZLLL;
                            if (interfaceC19353310gq != null) {
                                interfaceC19353310gq.onFail();
                            }
                        }
                    };
                    C19353010gn c19353010gn2 = params;
                    c0w32.LJFF = c19353010gn2.LJFF;
                    c0w32.LJI = c19353010gn2.LJI;
                    C19354910h6 c19354910h6LIZ = c0w32.LIZ();
                    contactPermissionDelegate2.getClass();
                    ContactPermissionDelegate.LJI(c19354910h6LIZ);
                }
            }

            @Override // X.InterfaceC19355710hE
            public final void LIZ() {
                Activity activity;
                if (params.LJ) {
                    Context context2 = context;
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                        ContactPermissionDelegate contactPermissionDelegate2 = ContactPermissionDelegate.LIZ;
                        C0W32 c0w32 = new C0W32(activity, tokenCert, c1146020for);
                        final C19353010gn c19353010gn = params;
                        c0w32.LJ = new InterfaceC19353310gq() { // from class: X.10gp
                            @Override // X.InterfaceC19353310gq
                            public final void onSuccess() {
                                C19352810gl.LIZIZ(c19353010gn, true);
                            }

                            @Override // X.InterfaceC19353310gq
                            public final void onFail() {
                                InterfaceC19353310gq interfaceC19353310gq = c19353010gn.LIZLLL;
                                if (interfaceC19353310gq != null) {
                                    interfaceC19353310gq.onFail();
                                }
                            }
                        };
                        c0w32.LIZLLL = 3;
                        C19354910h6 c19354910h6LIZ = c0w32.LIZ();
                        contactPermissionDelegate2.getClass();
                        ContactPermissionDelegate.LJFF(c19354910h6LIZ);
                        return;
                    }
                    return;
                }
                ContactPermissionDelegate.LIZ.getClass();
                ContactPermissionDelegate.LJII(true);
                C19352810gl.LIZIZ(params, true);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("action", "request permission");
                eventJsonBuilderNewBuilder.addValuePair("result", "success. enter contact activity auto grant Uid Permission. from only Did permission state to full permission state");
                ALog.i("contact_request_permission", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
            }
        };
        contactPermissionDelegate.getClass();
        ContactPermissionDelegate.LIZIZ(interfaceC19355710hE);
    }

    public static void LIZIZ(C19353010gn c19353010gn, boolean z) {
        Serializable serializable;
        Context context = c19353010gn.LIZ;
        String str = c19353010gn.LIZJ.LIZ.get("enter_from");
        if (str == null) {
            str = "recommend_contact";
        }
        Intent intentZ3 = ContactsActivity.Z3(context, str, z);
        Map<String, String> map = c19353010gn.LIZJ.LIZ;
        if (map instanceof Serializable) {
            serializable = (Serializable) map;
        } else {
            serializable = null;
        }
        intentZ3.putExtra("mob_map", serializable);
        Bundle bundle = c19353010gn.LJII;
        if (bundle != null) {
            intentZ3.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c19353010gn.LIZ, intentZ3);
        InterfaceC19353310gq interfaceC19353310gq = c19353010gn.LIZLLL;
        if (interfaceC19353310gq != null) {
            interfaceC19353310gq.onSuccess();
        }
    }
}
