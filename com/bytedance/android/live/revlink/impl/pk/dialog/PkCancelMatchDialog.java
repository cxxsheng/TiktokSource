package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1639270seQ;
import X.C20877716g8;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903516kI;
import X.C20903816kL;
import X.C20934316pG;
import X.C20935716pU;
import X.C20936016pX;
import X.C20962016tj;
import X.C210166176b;
import X.C210175176k;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20920216mz;
import X.InterfaceC20961816th;
import X.InterfaceC210069172i;
import Y.ACListenerS80S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkCancelMatchDialog extends LiveDialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final C20934316pG baseLinkOutListener;
    public final InterfaceC20920216mz connectServeice;
    public DataCenter dataCenter;
    public final InterfaceC20961816th linkOutManager;
    public IRoom room;

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC20920216mz interfaceC20920216mz = this.connectServeice;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(1, this.baseLinkOutListener);
        }
    }

    public PkCancelMatchDialog() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.room = room;
        this.connectServeice = C20901916k2.LIZ();
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        this.linkOutManager = interfaceC210069172iLJJIZ != null ? interfaceC210069172iLJJIZ.B9() : null;
        this.baseLinkOutListener = new C20934316pG() { // from class: X.175P
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Dialog dialog = this.a.getDialog();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Hg(C20962016tj params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Dialog dialog = this.a.getDialog();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    private final void initView() {
        boolean z;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null && c20903816kLLJIIIZ.LJIIIIZZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(R.string.__res_0x7f11aa58);
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI != null && iPKLinkBizDataServiceLJJJI.it0()) {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abf));
            }
        } else {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(R.string.__res_0x7f11aa5b);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._098_res_0x7f0ab128), new ACListenerS80S0100000_43(this, 47));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0___res_0x7f0ab155), new ACListenerS80S0100000_43(this, 48));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._090_res_0x7f0ab120), new ACListenerS80S0100000_43(this, 49));
    }

    private final void logInviteCancel() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        Map<String, String> map;
        HashMap map2 = new HashMap();
        C20903516kI.LIZ(map2);
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && (iPKLinkBizDataServiceLJIIIZ = c20903316kGLJJJJIZL.LJIIIZ()) != null) {
            String flexActivityId = iPKLinkBizDataServiceLJIIIZ.getFlexActivityId();
            if (flexActivityId.length() > 0) {
                map2.put("flex_activity_id", flexActivityId);
                C20877716g8 c20877716g8 = C210166176b.s;
                int iOrdinal = IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal();
                c20877716g8.getClass();
                C210175176k c210175176kLIZ = C20877716g8.LIZ(iOrdinal, flexActivityId);
                if (c210175176kLIZ != null && (map = c210175176kLIZ.LJFF) != null) {
                    map2.putAll(map);
                }
            }
        }
        map2.put("anchor_connection_type", "invite");
        map2.put("connection_type", "manual_pk");
        map2.put("source", "pk_banner");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite_cancel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        InterfaceC20920216mz interfaceC20920216mz = this.connectServeice;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.gx0(1, this.baseLinkOutListener);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.175o
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logClick(java.lang.String r6) {
        /*
            r5 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            X.16kG r0 = X.C20901916k2.LJJJJIZL()
            if (r0 == 0) goto L22
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.LJIILJJIL()
            if (r0 == 0) goto L22
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            java.lang.String r0 = X.C1639270seQ.LIZ(r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "invitee_id"
            r2.put(r0, r1)
        L22:
            java.lang.String r0 = "selection"
            r2.put(r0, r6)
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = X.C20901916k2.LJJJI()
            if (r0 == 0) goto L80
            boolean r1 = r0.it0()
            r0 = 1
            if (r1 != r0) goto L80
        L34:
            java.lang.String r1 = "invite_mode"
            if (r0 == 0) goto L7a
            java.lang.String r0 = "vote"
            r2.put(r1, r0)
        L3d:
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto L82
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_best_invite_recom_matching_selection"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        L7a:
            java.lang.String r0 = "routine_pk"
            r2.put(r1, r0)
            goto L3d
        L80:
            r0 = 0
            goto L34
        L82:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.PkCancelMatchDialog.logClick(java.lang.String):void");
    }

    public static final void initView$lambda$6(PkCancelMatchDialog pkCancelMatchDialog, View view) {
        pkCancelMatchDialog.logClick("wait");
        pkCancelMatchDialog.dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    public static final void initView$lambda$5(PkCancelMatchDialog pkCancelMatchDialog, View view) {
        IRoom iRoomLJIILJJIL;
        long jLIZJ;
        String secUid;
        if (pkCancelMatchDialog.room == null) {
            return;
        }
        pkCancelMatchDialog.logClick("cancel");
        Intrinsics.checkNotNull(pkCancelMatchDialog.room);
        C20901916k2.LJIIIZ();
        C20935716pU.LIZ("pop_window");
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && (iRoomLJIILJJIL = c20903316kGLJJJJIZL.LJIILJJIL()) != null) {
            pkCancelMatchDialog.logInviteCancel();
            InterfaceC20961816th interfaceC20961816th = pkCancelMatchDialog.linkOutManager;
            if (interfaceC20961816th != null) {
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                long id = iRoomLJIILJJIL.getId();
                String strLIZ = C1639270seQ.LIZ(iRoomLJIILJJIL.getOwner());
                IBaseUser owner = iRoomLJIILJJIL.getOwner();
                if (owner != null) {
                    secUid = owner.getSecUid();
                } else {
                    secUid = null;
                }
                interfaceC20961816th.LJFF(new C20962016tj(1, strLIZ, jLIZJ, secUid, id, 0, "click_cancel_dialog"), null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a5b, viewGroup, false);
    }
}
