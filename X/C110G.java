package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.110G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C110G implements InterfaceC19407610pb {
    public static final C110G a = new C110G();
    public static boolean b;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public final void LIZ(C19408410pj c19408410pj) {
        String uid;
        User user;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_merchant_workdesk_show", mapBuilder);
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        return new InterfaceC19408910po() { // from class: X.110F
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                iProfileCardEntryView2.LIZJ(c19408410pj2);
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                if (z) {
                    C110G.a.LIZ(c19408410pj2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJFF(X.C19408410pj r17, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r18, androidx.fragment.app.FragmentActivity r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 301
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C110F.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                if (z2) {
                    if (z && !C110G.b) {
                        C110G.a.LIZ(c19408410pj2);
                        C110G.b = true;
                        return;
                    }
                    return;
                }
                C110G.b = false;
            }
        };
    }
}
