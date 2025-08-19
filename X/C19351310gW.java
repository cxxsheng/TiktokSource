package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10gW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19351310gW {
    public final Context LIZ;
    public final C1146020for LIZIZ;
    public AbstractDialog LIZJ;
    public Function0<Unit> LIZLLL;
    public C1297340jkv LJ;
    public final String LJFF;
    public Function0<Unit> LJI;

    public C19351310gW(Context context, C1146020for mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = context;
        this.LIZIZ = mobParams;
        this.LJFF = "bpea-contact_cold_launch_dialog";
        this.LIZJ = C1148430fsk.LIZ(context, mobParams, new C1148410fsi() { // from class: X.10gU
            @Override // X.C1148410fsi
            public final void LIZLLL() {
                Function0<Unit> function0 = this.LIZ.LJI;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.C1148410fsi
            public final void LJ() {
                FragmentActivity fragmentActivity;
                this.LIZ.getClass();
                C19351010gT.LIZ = true;
                if (Intrinsics.areEqual(this.LIZ.LIZIZ.LIZ.get("enter_from"), "homepage_hot")) {
                    Activity activityLIZ = C0WV9.LIZ(this.LIZ.LIZ);
                    if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                        C19351310gW c19351310gW = this.LIZ;
                        C1297340jkv c1297340jkv = new C1297340jkv(fragmentActivity);
                        c19351310gW.LJ = c1297340jkv;
                        c1297340jkv.LIZJ();
                    }
                }
            }

            @Override // X.C1148410fsi
            public final void LIZIZ() {
                SharePrefCache.inst().getConfirmUploadContacts().LIZLLL(Boolean.TRUE, false);
                ContactPermissionDelegate.LIZ.getClass();
                ContactPermissionDelegate.LJII(true);
                if (!TextUtils.isEmpty(C19350910gS.LIZ())) {
                    C19350910gS.LIZ.storeBoolean(C19350910gS.LIZ(), true);
                }
                C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
                Context context2 = this.LIZ.LIZ;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                C0W32 c0w32 = new C0W32((Activity) context2, TokenCert.Companion.with(this.LIZ.LJFF), this.LIZ.LIZIZ);
                c0w32.LIZLLL = 2;
                c0w32.LJFF = true;
                c0w32.LJI = false;
                final C19351310gW c19351310gW = this.LIZ;
                c0w32.LJ = new InterfaceC19353310gq() { // from class: X.105Z
                    @Override // X.InterfaceC19353310gq
                    public final void onFail() {
                    }

                    @Override // X.InterfaceC19353310gq
                    public final void onSuccess() {
                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live", UGCMonitor.EVENT_COMMENT, "post"});
                        String str = c19351310gW.LIZIZ.LIZ.get("enter_from");
                        if (str == null) {
                            str = "";
                        }
                        if (!listListOf.contains(str)) {
                            InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
                            C19351310gW c19351310gW2 = c19351310gW;
                            C821120W2x c821120W2x = new C821120W2x(c19351310gW2.LIZ, TokenCert.Companion.with(c19351310gW2.LJFF), c19351310gW.LIZIZ);
                            c821120W2x.LJ = false;
                            interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
                        }
                    }
                };
                c0w3kLIZIZ.LJI(c0w32.LIZ());
            }

            @Override // X.C1148410fsi
            public final void LIZJ() {
                String aid;
                C19351010gT.LIZ = false;
                C1297340jkv c1297340jkv = this.LIZ.LJ;
                if (c1297340jkv != null) {
                    if (c1297340jkv.LIZLLL) {
                        EventBusWrapper.unregister(c1297340jkv);
                        c1297340jkv.LIZ.getLifecycle().removeObserver(c1297340jkv.LIZJ);
                        c1297340jkv.LIZLLL = false;
                    }
                    Aweme awemeAl1 = C2002107m4.al1(c1297340jkv.LIZ);
                    if (c1297340jkv.LIZIZ() && awemeAl1 != null && C1297340jkv.LIZ(awemeAl1)) {
                        String aid2 = awemeAl1.getAid();
                        Aweme aweme = c1297340jkv.LIZIZ;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid2, aid)) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }
                    c1297340jkv.LIZIZ = null;
                }
                Function0<Unit> function0 = this.LIZ.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }
}
