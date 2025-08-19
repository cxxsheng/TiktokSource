package com.bytedance.android.live.livepkaudience.dialog;

import X.C0BXQ;
import X.C0BXS;
import X.C0BXT;
import X.C0BXU;
import X.C0CAB;
import X.C0CNM;
import X.C0XF0;
import X.C1621630sBy;
import X.C1752906my;
import X.C294000BXn;
import X.C294560BZr;
import X.C295260Baz;
import X.C295340Bb7;
import X.C316590CMk;
import X.C316690CMu;
import X.C849740XEz;
import X.InterfaceC294550BZq;
import X.InterfaceC295410BbE;
import X.InterfaceC316670CMs;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.dialog.PkAudienceListInviteDialogFragment;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceInviteListPresenter;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class PkAudienceListInviteDialogFragment extends BasePkAudienceInviteListFragment {
    public static final /* synthetic */ int H = 0;
    public DataCenter B;
    public C0BXS C;
    public boolean F;
    public final C0BXT D = new InterfaceC295410BbE() { // from class: X.0BXT
        @Override // X.InterfaceC295410BbE
        public final void LIZJ(LinkPlayerInfo linkPlayerInfo) {
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        }

        @Override // X.InterfaceC295410BbE
        public final void isGame() {
        }

        @Override // X.InterfaceC295410BbE
        public final void LIZ(LinkPlayerInfo linkPlayerInfo) {
            Context context;
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
            PkAudienceListInviteDialogFragment pkAudienceListInviteDialogFragment = this.LIZ;
            DataCenter dataCenter = pkAudienceListInviteDialogFragment.B;
            if (dataCenter == null || (context = pkAudienceListInviteDialogFragment.getContext()) == null) {
                return;
            }
            LinkPKGameInteractPanel.Companion.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0CNJ.LIZ(context, dataCenter, linkPlayerInfo, "seat"));
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null) {
                c0cnmLIZ.hideInteractDialog();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[PHI: r10
          0x0051: PHI (r10v7 java.lang.String) = (r10v4 java.lang.String), (r10v8 java.lang.String) binds: [B:18:0x004f, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[PHI: r10
          0x0057: PHI (r10v6 java.lang.String) = (r10v4 java.lang.String), (r10v7 java.lang.String) binds: [B:18:0x004f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x013c A[PHI: r10
          0x013c: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:53:0x0133, B:51:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r1v0, types: [X.0BXS] */
        @Override // X.InterfaceC295410BbE
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(final com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r16) {
            /*
                Method dump skipped, instructions count: 359
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0BXT.LIZIZ(com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo):void");
        }
    };
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 148));
    public final C0BXQ G = new C0BXU() { // from class: X.0BXQ
        @Override // X.C0BXU, X.C0CAA
        public final void Q7(String uid, LinkInviteResult result) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(result, "result");
            super.Q7(uid, result);
            this.a.GV(false);
        }
    };

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment
    public final boolean EV() {
        return false;
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment, X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/PkAudienceListInviteDialogFragment";
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment, X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PkAudienceListInviteDialogFragment";
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment, X.AbstractC293330BUy
    public final String getTitle() {
        return "";
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment
    public final DataCenter HV() {
        return this.B;
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment
    public final LinkPkUserInfoCenter CV() {
        return (LinkPkUserInfoCenter) this.E.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        GV(this.F);
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment, X.AbstractC293330BUy
    public final float uV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC294550BZq interfaceC294550BZqLIZ;
        PkAdminLinkManager pkAdminLinkManagerR1;
        PkAdminLinkManager pkAdminLinkManagerR12;
        InterfaceC316670CMs interfaceC316670CMsLIZ;
        C0CAB c0cabLLLLIIIILLL;
        C0CAB c0cabLLLLIIIILLL2;
        super.onDestroy();
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZ = null;
        }
        if (this.f5986m) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ2 = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ2 != null && (c0cabLLLLIIIILLL2 = interfaceC316670CMsLIZ2.LLLLIIIILLL()) != null) {
                c0cabLLLLIIIILLL2.LJFF(this.G);
            }
            C0BXS c0bxs = this.C;
            if (c0bxs != null && (interfaceC316670CMsLIZ = C316590CMk.LIZ()) != null && (c0cabLLLLIIIILLL = interfaceC316670CMsLIZ.LLLLIIIILLL()) != null) {
                c0cabLLLLIIIILLL.LJFF(c0bxs);
                return;
            }
            return;
        }
        InterfaceC294550BZq.q2.getClass();
        InterfaceC294550BZq interfaceC294550BZqLIZ2 = C294560BZr.LIZ();
        if (interfaceC294550BZqLIZ2 != null && (pkAdminLinkManagerR12 = interfaceC294550BZqLIZ2.r1()) != null) {
            pkAdminLinkManagerR12.LJFF(this.G);
        }
        C0BXS c0bxs2 = this.C;
        if (c0bxs2 == null || (interfaceC294550BZqLIZ = C294560BZr.LIZ()) == null || (pkAdminLinkManagerR1 = interfaceC294550BZqLIZ.r1()) == null) {
            return;
        }
        pkAdminLinkManagerR1.LJFF(c0bxs2);
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PkAudienceInviteListPresenter pkAudienceInviteListPresenter = new PkAudienceInviteListPresenter(this.l, this);
        this.e = pkAudienceInviteListPresenter;
        pkAudienceInviteListPresenter.LIZ = this;
    }

    @Override // com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        PkAdminLinkManager pkAdminLinkManagerR1;
        String strFa;
        C0CAB c0cabLLLLIIIILLL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            final C0BXT c0bxt = this.D;
            c849740XEz.LLLLJI(C294000BXn.class, new C0XF0<C294000BXn, C295340Bb7>(c0bxt) { // from class: X.0Bb2
                public final InterfaceC295410BbE b;
                public final int c;

                {
                    Intrinsics.checkNotNullParameter(c0bxt, "callback");
                    this.b = c0bxt;
                    this.c = 1;
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C294000BXn item) {
                    C295340Bb7 holder = (C295340Bb7) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (this.c != 1) {
                        item.getClass();
                        holder.getClass();
                        Intrinsics.checkNotNullParameter(null, "linkPlayerInfo");
                        holder.a.isGame();
                        UtilityKotlinExtentionsKt.LJIL(holder.c);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, new ACListenerS18S0200000_4(holder, 12));
                        throw null;
                    }
                    item.getClass();
                    throw null;
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cbd, parent, false);
                    List<InterfaceC295390BbC> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295390BbC[]{C295320Bb5.LIZ, C295330Bb6.LIZ, C295350Bb8.LIZ, C295790Bbq.LIZ, C295210Bau.LIZ});
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                    for (InterfaceC295390BbC interfaceC295390BbC : listListOf) {
                        AbstractC295400BbD abstractC295400BbDLIZIZ = interfaceC295390BbC.LIZIZ();
                        Context context = inflater.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Pair pair = new Pair(abstractC295400BbDLIZIZ, interfaceC295390BbC.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C295340Bb7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b, linkedHashMap);
                }
            });
        }
        C849740XEz c849740XEz2 = this.g;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(LinkPlayerInfo.class, new C295260Baz(this.D, 1));
        }
        if (this.f5986m) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null && (c0cabLLLLIIIILLL = interfaceC316670CMsLIZ.LLLLIIIILLL()) != null) {
                c0cabLLLLIIIILLL.LIZ(this.G);
            }
            C0CNM.w2.getClass();
            C0CNM c0cnmLIZ = C316690CMu.LIZ();
            if (c0cnmLIZ != null) {
                strFa = c0cnmLIZ.Fa();
            } else {
                strFa = null;
            }
            if (!TextUtils.isEmpty(strFa) && this.F) {
                ToastUtil.centerToast(R.string.__res_0x7f118f51);
                return;
            }
            return;
        }
        InterfaceC294550BZq.q2.getClass();
        InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
        if (interfaceC294550BZqLIZ == null || (pkAdminLinkManagerR1 = interfaceC294550BZqLIZ.r1()) == null) {
            return;
        }
        pkAdminLinkManagerR1.LIZ(this.G);
    }
}
