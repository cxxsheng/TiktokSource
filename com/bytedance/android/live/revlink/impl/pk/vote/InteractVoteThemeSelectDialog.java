package com.bytedance.android.live.revlink.impl.pk.vote;

import X.AbstractC20930516oe;
import X.C0XF0;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C20299114Oc;
import X.C20901916k2;
import X.C20903616kJ;
import X.C20903816kL;
import X.C20903916kM;
import X.C20936016pX;
import X.C210144175f;
import X.C210146175h;
import X.C849740XEz;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20912116lg;
import X.InterfaceC20941316qO;
import X.InterfaceC210147175i;
import Y.ACListenerS80S0100000_43;
import Y.AObjectS180S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class InteractVoteThemeSelectDialog extends LiveDialogFragment implements InterfaceC210147175i {
    public C849740XEz adapter;
    public C20299114Oc initSelectVoteData;
    public C20299114Oc mSelectVoteData;
    public List<? extends IVoteSetting> mThemeList;
    public InterfaceC210147175i selectListener;
    public long selectThemeId;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public ArrayList<C210144175f> itemList = new ArrayList<>();
    public final Observer<AbstractC20930516oe> pkStateObserver = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 155);

    public final C20299114Oc getInitSelectVoteData() {
        return this.initSelectVoteData;
    }

    public final List<IVoteSetting> getMThemeList() {
        return this.mThemeList;
    }

    public final InterfaceC210147175i getSelectListener() {
        return this.selectListener;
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
        LiveData<AbstractC20930516oe> liveDataN61;
        super.onDestroy();
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && (liveDataN61 = interfaceC20912116lgLJJJJ.n61()) != null) {
            liveDataN61.removeObserver(this.pkStateObserver);
        }
    }

    private final void updateList() {
        ArrayList<C210144175f> arrayList = this.itemList;
        if (arrayList != null) {
            Iterator<C210144175f> it = arrayList.iterator();
            while (it.hasNext()) {
                C210144175f next = it.next();
                C20299114Oc c20299114Oc = this.mSelectVoteData;
                boolean z = false;
                if (c20299114Oc != null && next.LIZ == c20299114Oc.LIZ) {
                    z = true;
                }
                next.LIZJ = z;
            }
        }
        ArrayList<C210144175f> arrayList2 = this.itemList;
        if (arrayList2 != null) {
            C849740XEz c849740XEz = this.adapter;
            if (c849740XEz != null) {
                c849740XEz.setItems(arrayList2);
            }
            C849740XEz c849740XEz2 = this.adapter;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
        }
    }

    private final void initList() {
        this.itemList.clear();
        C20299114Oc c20299114Oc = this.initSelectVoteData;
        if (c20299114Oc != null) {
            this.itemList.add(new C210144175f(c20299114Oc.LIZ, c20299114Oc.LIZIZ, true, this));
        }
        List<? extends IVoteSetting> list = this.mThemeList;
        if (list != null) {
            for (IVoteSetting iVoteSetting : list) {
                C20299114Oc c20299114Oc2 = this.initSelectVoteData;
                if (c20299114Oc2 == null || iVoteSetting.getVoteType() != c20299114Oc2.LIZ) {
                    ArrayList<C210144175f> arrayList = this.itemList;
                    if (arrayList != null) {
                        arrayList.add(new C210144175f(iVoteSetting.getVoteType(), iVoteSetting.getVoteDes(), false, this));
                    }
                }
            }
        }
        ArrayList<C210144175f> arrayList2 = this.itemList;
        if (arrayList2 != null) {
            C849740XEz c849740XEz = this.adapter;
            if (c849740XEz != null) {
                c849740XEz.setItems(arrayList2);
            }
            C849740XEz c849740XEz2 = this.adapter;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
        }
    }

    private final void initView() {
        this.mSelectVoteData = this.initSelectVoteData;
        C849740XEz c849740XEz = new C849740XEz();
        this.adapter = c849740XEz;
        c849740XEz.LLLLJI(C210144175f.class, new C0XF0<C210144175f, C210146175h>() { // from class: X.175g
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc8, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C210146175h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C210144175f c210144175f) {
                int i;
                C210146175h holder = (C210146175h) viewHolder;
                C210144175f item = c210144175f;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.a = item.LIZ;
                String str = item.LIZIZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                holder.b = str;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3el_res_0x7f0abf11);
                String str3 = item.LIZIZ;
                if (str3 != null) {
                    str2 = str3;
                }
                textView.setText(str2);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.nhy);
                if (item.LIZJ) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS80S0100000_43(item, 156));
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.wq0)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.wq0)).setAdapter(this.adapter);
        initList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.tv_confirm), new ACListenerS80S0100000_43(this, 157));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_back), new ACListenerS80S0100000_43(this, 158));
    }

    private final void logConfirm() {
        String string;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String str;
        int iLJFF;
        String str2;
        HashMap map = new HashMap();
        String str3 = "";
        if (C20903616kJ.LIZJ()) {
            string = "2";
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII == null || (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) == null || (onlineUserList = linkUserCenter.getOnlineUserList()) == null || (string = Integer.valueOf(onlineUserList.size()).toString()) == null) {
                string = "";
            }
        }
        map.put("anchor_connect_status", string);
        if (C20903616kJ.LIZIZ()) {
            str = "pve_participate";
        } else if (C20903616kJ.LIZJ()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        map.put("source", str);
        C20299114Oc c20299114Oc = this.mSelectVoteData;
        if (c20299114Oc != null && (str2 = c20299114Oc.LIZIZ) != null) {
            str3 = str2;
        }
        map.put("theme", str3);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            iLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        map.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_vote_theme_setting_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void logShow() {
        String string;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String str;
        int iLJFF;
        HashMap map = new HashMap();
        if (C20903616kJ.LIZJ()) {
            string = "2";
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII == null || (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) == null || (onlineUserList = linkUserCenter.getOnlineUserList()) == null || (string = Integer.valueOf(onlineUserList.size()).toString()) == null) {
                string = "";
            }
        }
        map.put("anchor_connect_status", string);
        if (C20903616kJ.LIZJ()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        map.put("source", str);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            iLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        map.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_vote_theme_setting_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setInitSelectVoteData(C20299114Oc c20299114Oc) {
        this.initSelectVoteData = c20299114Oc;
    }

    public final void setMThemeList(List<? extends IVoteSetting> list) {
        this.mThemeList = list;
    }

    public final void setSelectListener(InterfaceC210147175i interfaceC210147175i) {
        this.selectListener = interfaceC210147175i;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
    }

    @Override // X.InterfaceC210147175i
    public void onSelect(C20299114Oc themeData) {
        Intrinsics.checkNotNullParameter(themeData, "themeData");
        this.mSelectVoteData = themeData;
        updateList();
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

    public static final void initView$lambda$2(InteractVoteThemeSelectDialog interactVoteThemeSelectDialog, View view) {
        InterfaceC210147175i interfaceC210147175i;
        C20299114Oc c20299114Oc = interactVoteThemeSelectDialog.mSelectVoteData;
        if (c20299114Oc != null && (interfaceC210147175i = interactVoteThemeSelectDialog.selectListener) != null) {
            interfaceC210147175i.onSelect(c20299114Oc);
        }
        interactVoteThemeSelectDialog.logConfirm();
        interactVoteThemeSelectDialog.dismiss();
    }

    public static final void pkStateObserver$lambda$0(InteractVoteThemeSelectDialog interactVoteThemeSelectDialog, AbstractC20930516oe abstractC20930516oe) {
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && interfaceC20912116lgLJJJJ.LLLF() && abstractC20930516oe.LIZ()) {
            interactVoteThemeSelectDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LiveData<AbstractC20930516oe> liveDataN61;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        logShow();
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && (liveDataN61 = interfaceC20912116lgLJJJJ.n61()) != null) {
            liveDataN61.observeForever(this.pkStateObserver);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39db, viewGroup, false);
    }
}
