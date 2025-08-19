package X;

import Y.AObjectS134S0000000_43;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20985616xX extends C1627510sLS implements InterfaceC20862616dh {
    public final Context b;

    public C20985616xX(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    public static boolean Zk1(C20985616xX c20985616xX) {
        InterfaceC20941316qO linkUserCenter;
        String strLIZJ = C20986716xi.LIZJ();
        c20985616xX.getClass();
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
            return linkUserCenter.LLILLJJLI(strLIZJ);
        }
        return false;
    }

    public final void al1(String info) {
        InterfaceC20896516jA interfaceC20896516jALIZ;
        InterfaceC1702406ep<InterfaceC20964616u9> interfaceC1702406epGl1;
        InterfaceC20964616u9 value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        NextLiveData<Boolean> nextLiveDataIF0;
        NextLiveData<Boolean> nextLiveDataZN0;
        PkAnchorLauncher pkAnchorLauncherZk1;
        MutableLiveData mutableLiveData;
        T value2;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!AnonymousClass1768.LIZJ()) {
            C176G c176g = RandomPKCheckFragment.Companion;
            RandomMatchCheckSource randomMatchCheckSource = RandomMatchCheckSource.MultiPKUserListFragment;
            Boolean bool = Boolean.TRUE;
            c176g.getClass();
            RandomPKCheckFragment randomPKCheckFragmentLIZ = C176G.LIZ(randomMatchCheckSource, null, bool, info);
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.b);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                randomPKCheckFragmentLIZ.show(supportFragmentManager, "random_pk_check_fragment");
                return;
            }
            return;
        }
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) != null && !interfaceC20905916kgLJII.rI0()) {
            C21198317qk.LIZ(R.string.__res_0x7f119c87, 0);
            C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
            if (c20920816n5LJJJJJL != null) {
                c20920816n5LJJJJJL.LIZLLL(0);
            }
        } else {
            InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
            if (interfaceC20912116lgLJJJJ != null && (pkAnchorLauncherZk1 = interfaceC20912116lgLJJJJ.zk1()) != null && (mutableLiveData = pkAnchorLauncherZk1.LJIILLIIL) != null && (value2 = mutableLiveData.getValue()) != 0 && (value2 instanceof C20929116oQ)) {
                C21198317qk.LIZ(R.string.__res_0x7f11aa98, 0);
            } else {
                InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
                if ((interfaceC20896516jALIZ2 != null && (nextLiveDataZN0 = interfaceC20896516jALIZ2.zN0()) != null && Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE)) || ((interfaceC20896516jALIZ = C20868716eg.LIZ()) != null && (nextLiveDataIF0 = interfaceC20896516jALIZ.IF0()) != null && Intrinsics.areEqual(nextLiveDataIF0.getValue(), Boolean.TRUE))) {
                    C21198317qk.LIZ(R.string.__res_0x7f119c89, 0);
                } else {
                    C20920816n5 c20920816n5LJJJJJL2 = C20901916k2.LJJJJJL();
                    if (c20920816n5LJJJJJL2 != null) {
                        c20920816n5LJJJJJL2.LIZLLL(1);
                    }
                    C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
                    if (c20876516fwLJJIIJ != null && (interfaceC1162204ZtCl1 = c20876516fwLJJIIJ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue() && !Zk1(this)) {
                        C21198317qk.LIZ(R.string.__res_0x7f11a70e, 0);
                        return;
                    }
                    C20881916go c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI();
                    if (c20881916goLJJIJIIJI != null && (interfaceC1702406epGl1 = c20881916goLJJIJIIJI.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null) {
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), info, (Class<Object>) IBattleGetPanelAutoMatchInfo.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        value.sg((InterfaceC20983916xG) objFromJson, 6, true, 0, "", new AObjectS134S0000000_43(60));
                        return;
                    }
                    return;
                }
            }
        }
        C21223317um.LIZJ(4, "ttlive_anchor_link_panel", "intercept openMultiTeamPkInvitePanel", null);
    }
}
