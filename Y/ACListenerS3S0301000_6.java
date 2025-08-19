package Y;

import X.AbstractC1859050yMu;
import X.C05JX;
import X.C0B4F;
import X.C0B4H;
import X.C0B6F;
import X.C0B7U;
import X.C0BFQ;
import X.C0XNL;
import X.C1838050xp2;
import X.C2284211EMe;
import X.C2359291HGy;
import X.C288140BAz;
import X.C528780Khl;
import X.C528800Khn;
import X.InterfaceC527800KgB;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.search.impl.search.LiveSearchHistoryManager;
import com.bytedance.android.livesdk.feed.widget.LiveTabIndicator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.EcAssetItemViewHolder;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$NAVIGATE;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression;
import com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcImpressionItemView;
import com.ss.android.ugc.aweme.poi.ui.detail.PoiUgcCommentTagLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS3S0301000_6 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$0(aCListenerS3S0301000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$1(aCListenerS3S0301000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$2(aCListenerS3S0301000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$3(aCListenerS3S0301000_6, view);
        }
    }

    public static final void onClick$4(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$4(aCListenerS3S0301000_6, view);
        }
    }

    public static final void onClick$5(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$5(aCListenerS3S0301000_6, view);
        }
    }

    public static final void onClick$6(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS3S0301000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0301000_6.class.getName());
            LIZ$6(aCListenerS3S0301000_6, view);
        }
    }

    public static void LIZ$1(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String simpleName;
        Context context;
        View view2 = (View) aCListenerS3S0301000_6.l0;
        if (view2 != null && (context = view2.getContext()) != null) {
            C1838050xp2 c1838050xp2 = (C1838050xp2) aCListenerS3S0301000_6.l1;
            int i = aCListenerS3S0301000_6.i3;
            AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) aCListenerS3S0301000_6.l2;
            C0B7U c0b7u = c1838050xp2.Z;
            if (c0b7u != null) {
                c0b7u.LLILII(i, 15, context, abstractC1859050yMu);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.unreadsessions.vie.PrivateSessionManagerViewHolder$initClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_unreadsessions_viewholder_PrivateSessionManagerViewHolder$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String simpleName;
        Context context;
        View view2 = (View) aCListenerS3S0301000_6.l0;
        if (view2 != null && (context = view2.getContext()) != null) {
            C1838050xp2 c1838050xp2 = (C1838050xp2) aCListenerS3S0301000_6.l1;
            int i = aCListenerS3S0301000_6.i3;
            AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) aCListenerS3S0301000_6.l2;
            C0B7U c0b7u = c1838050xp2.Z;
            if (c0b7u != null) {
                c0b7u.LLILII(i, 2, context, abstractC1859050yMu);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.unreadsessions.vie.PrivateSessionManagerViewHolder$initClickListener$2", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_unreadsessions_viewholder_PrivateSessionManagerViewHolder$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$7(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        LiveTabIndicator liveTabIndicator = (LiveTabIndicator) aCListenerS3S0301000_6.l0;
        int i = aCListenerS3S0301000_6.i3;
        C2284211EMe c2284211EMe = (C2284211EMe) aCListenerS3S0301000_6.l1;
        C05JX c05jx = (C05JX) aCListenerS3S0301000_6.l2;
        int childCount = liveTabIndicator.a.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (i2 != i) {
                ((C05JX) liveTabIndicator.a.getChildAt(i2)).setChecked(false);
                C2284211EMe c2284211EMe2 = liveTabIndicator.e.get(i2);
                c2284211EMe2.LJIJ = false;
                ((HashMap) liveTabIndicator.d).put(Long.valueOf(c2284211EMe2.LJFF()), Boolean.FALSE);
            }
        }
        c2284211EMe.LJIJ = true;
        c05jx.setChecked(true);
        ((HashMap) liveTabIndicator.d).put(Long.valueOf(c2284211EMe.LJFF()), Boolean.TRUE);
        C0BFQ c0bfq = liveTabIndicator.b;
        if (c0bfq != null) {
            c0bfq.LIZ(c2284211EMe);
        }
    }

    public static void LIZ$0(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String simpleName;
        aCListenerS3S0301000_6.getClass();
        String keyword = ((C288140BAz) aCListenerS3S0301000_6.l0).LIZ();
        int i = aCListenerS3S0301000_6.i3;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        HashMap map = new HashMap();
        map.put("action_type", "clear");
        map.put("search_keyword", keyword);
        map.put("order", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_history", false, map, new Object[0]);
        ((C0B4H) aCListenerS3S0301000_6.l1).LIZ(((C0B4F) aCListenerS3S0301000_6.l2).getAdapterPosition());
        LiveSearchHistoryManager liveSearchHistoryManager = LiveSearchHistoryManager.LIZ;
        C0B6F c0b6f = new C0B6F(((C288140BAz) aCListenerS3S0301000_6.l0).LIZ());
        liveSearchHistoryManager.getClass();
        List listLIZ = LiveSearchHistoryManager.LIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZ) {
            if (!TextUtils.equals(c0b6f.LIZ(), ((C0B6F) obj).LIZ())) {
                arrayList.add(obj);
            }
        }
        LiveSearchHistoryManager.LIZIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.LiveSearchSugHistoryViewHolder$bind$2", "com_ss_android_ugc_aweme_discover_adapter_LiveSearchSugHistoryViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String simpleName;
        C528800Khn c528800Khn = (C528800Khn) aCListenerS3S0301000_6.l0;
        if (c528800Khn.LJ != EcItemStatus.FAILED) {
            if (((EcAssetItemViewHolder) aCListenerS3S0301000_6.l1).k) {
                EcAssetListSceneAdapter ecAssetListSceneAdapter = (EcAssetListSceneAdapter) aCListenerS3S0301000_6.l2;
                EcAssetListApi$NAVIGATE ecAssetListApi$NAVIGATE = EcAssetListApi$NAVIGATE.TO_PREVIEW_MEDIA;
                int i = aCListenerS3S0301000_6.i3;
                ecAssetListSceneAdapter.getClass();
                Intrinsics.checkNotNullParameter(ecAssetListApi$NAVIGATE, "goto");
                ecAssetListSceneAdapter.p.Yk1(ecAssetListApi$NAVIGATE, i);
            }
        } else {
            InterfaceC527800KgB interfaceC527800KgB = ((EcAssetListSceneAdapter) aCListenerS3S0301000_6.l2).r;
            C528780Khl c528780Khl = c528800Khn.LIZ;
            Intrinsics.checkNotNull(c528780Khl);
            interfaceC527800KgB.BF0(aCListenerS3S0301000_6.i3, ((C528800Khn) aCListenerS3S0301000_6.l0).LIZLLL, c528780Khl);
            ((EcAssetItemViewHolder) aCListenerS3S0301000_6.l1).k2((C528800Khn) aCListenerS3S0301000_6.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ada.EcAssetItemViewHolder$setClickListener$1", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_adapter_EcAssetItemViewHolder$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String simpleName;
        EcAssetItemViewHolder ecAssetItemViewHolder = (EcAssetItemViewHolder) aCListenerS3S0301000_6.l0;
        EcAssetListSceneAdapter ecAssetListSceneAdapter = (EcAssetListSceneAdapter) aCListenerS3S0301000_6.l1;
        int i = aCListenerS3S0301000_6.i3;
        C528800Khn c528800Khn = (C528800Khn) aCListenerS3S0301000_6.l2;
        ecAssetItemViewHolder.getClass();
        c528800Khn.LIZJ = !c528800Khn.LIZJ;
        ecAssetListSceneAdapter.p.dl1(ecAssetListSceneAdapter.LLLLLILLIL().size());
        ecAssetListSceneAdapter.notifyItemChanged(i);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ada.EcAssetItemViewHolder$setClickListener$2", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_adapter_EcAssetItemViewHolder$setClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String simpleName;
        EcAssetItemViewHolder ecAssetItemViewHolder = (EcAssetItemViewHolder) aCListenerS3S0301000_6.l0;
        EcAssetListSceneAdapter ecAssetListSceneAdapter = (EcAssetListSceneAdapter) aCListenerS3S0301000_6.l1;
        int i = aCListenerS3S0301000_6.i3;
        C528800Khn c528800Khn = (C528800Khn) aCListenerS3S0301000_6.l2;
        ecAssetItemViewHolder.getClass();
        c528800Khn.LIZJ = !c528800Khn.LIZJ;
        ecAssetListSceneAdapter.p.dl1(ecAssetListSceneAdapter.LLLLLILLIL().size());
        ecAssetListSceneAdapter.notifyItemChanged(i);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ada.EcAssetItemViewHolder$setClickListener$3", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_adapter_EcAssetItemViewHolder$setClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS3S0301000_6 aCListenerS3S0301000_6, View view) {
        String str;
        String simpleName;
        PoiUgcCommentTagLayout poiUgcCommentTagLayout = (PoiUgcCommentTagLayout) aCListenerS3S0301000_6.l0;
        PoiUgcImpression poiUgcImpression = (PoiUgcImpression) aCListenerS3S0301000_6.l1;
        if (((PoiUgcImpressionItemView) aCListenerS3S0301000_6.l2).E1()) {
            str = "cancel";
        } else {
            str = "choose";
        }
        poiUgcCommentTagLayout.LIZIZ("click_poi_impression_content", poiUgcImpression, str);
        Function2<Integer, Boolean, Unit> impressionClick = ((PoiUgcCommentTagLayout) aCListenerS3S0301000_6.l0).getImpressionClick();
        if (impressionClick != null) {
            impressionClick.invoke(Integer.valueOf(aCListenerS3S0301000_6.i3), Boolean.valueOf(!((PoiUgcImpressionItemView) aCListenerS3S0301000_6.l2).E1()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0301000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.PoiUgcCommentTagLayout$handleImpressions$1$1$1", "com_ss_android_ugc_aweme_poi_ui_detail_PoiUgcCommentTagLayout$handleImpressions$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S0301000_6(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i3 = i;
        this.l2 = obj3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS3S0301000_6(int r2, X.C528800Khn r3, com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.EcAssetItemViewHolder r4, com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            int r6 = 3 - r6
            if (r6 == 0) goto L13
            r0 = r1
            r0.l0 = r4
            r0.l1 = r5
            r0.i3 = r2
            r0.l2 = r3
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r5
            r0.i3 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS3S0301000_6.<init>(int, X.0Khn, com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.EcAssetItemViewHolder, com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter, int):void");
    }
}
