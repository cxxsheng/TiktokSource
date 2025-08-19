package X;

import Y.ACListenerS44S0200000_32;
import Y.ACListenerS80S0100000_43;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBattleBanUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleUserSettingsListResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210218178b extends AnonymousClass1795 {
    public static final /* synthetic */ int p = 0;
    public Map<Integer, View> f = new LinkedHashMap();
    public int g = 2;
    public boolean h = true;
    public C849740XEz j;
    public ArrayList<Object> k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public View f4401m;
    public C178U n;
    public final String o;

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPkBanListFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPkBanListFragment";
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        return 432.0f;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.l, null);
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZ = null;
        }
    }

    @Override // X.AnonymousClass1795
    public final void EV() {
        View view = this.f4401m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            view = null;
        }
        view.setVisibility(8);
        HV(null);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.h) {
            AnonymousClass1790 anonymousClass1790 = (AnonymousClass1790) this.e;
            if (anonymousClass1790 != null) {
                anonymousClass1790.LJFF("", true);
            }
            this.h = false;
        }
    }

    public C210218178b() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InteractPkBanListFragment_<init>_mHandler");
        this.l = transmitHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/ttlive_bg_pk_ban_empty.png");
        this.o = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r0
      0x0027: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:12:0x0024, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // X.AnonymousClass1754
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getTitle() {
        /*
            r3 = this;
            int r1 = r3.g
            r0 = 2
            java.lang.String r2 = ""
            if (r1 != r0) goto L17
            android.content.Context r1 = r3.getContext()
            if (r1 == 0) goto L16
            r0 = 2131857089(0x7f118ec1, float:1.9347928E38)
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L27
        L16:
            return r2
        L17:
            android.content.Context r1 = r3.getContext()
            if (r1 == 0) goto L16
            r0 = 2131857088(0x7f118ec0, float:1.9347926E38)
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L27
            return r2
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210218178b.getTitle():java.lang.String");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AnonymousClass1790 anonymousClass1790 = (AnonymousClass1790) this.e;
        if (anonymousClass1790 != null) {
            anonymousClass1790.LJII();
        }
        ArrayList<Object> arrayList = this.k;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataList");
            arrayList = null;
        }
        arrayList.clear();
        ((LinkedHashMap) this.f).clear();
    }

    public final Map<String, String> GV() {
        String str;
        IRoom room;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            linkedHashMap.put("anchor_id", String.valueOf(room.getId()));
            linkedHashMap.put("room_id", String.valueOf(C1639270seQ.LIZ(room.getOwner())));
        }
        if (this.g == 2) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        linkedHashMap.put("reject_type", str);
        return linkedHashMap;
    }

    @Override // X.AnonymousClass1754
    public final View xV() {
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
        C179W c179w = IAssetsModel.Companion;
        c179w.getClass();
        float f = 32;
        int iLIZJ = C1621630sBy.LIZJ(f);
        c179w.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new RelativeLayout.LayoutParams(iLIZJ, C1621630sBy.LIZJ(f)));
        autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086acd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS80S0100000_43(this, 80));
        LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        return autoRTLImageView;
    }

    @Override // X.AnonymousClass1795
    public final void FV(IBattleUserSettingsListResponse iBattleUserSettingsListResponse) {
        View view = this.f4401m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            view = null;
        }
        view.setVisibility(8);
        HV(iBattleUserSettingsListResponse);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
            recyclerView.requestLayout();
        }
        if (this.h && z) {
            this.l.post(new ARunnableS379S0100000_43(this, 17));
            this.h = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HV(com.bytedance.android.livesdk.link.model.IBattleUserSettingsListResponse r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210218178b.HV(com.bytedance.android.livesdk.link.model.IBattleUserSettingsListResponse):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1773] */
    @Override // X.InterfaceC1628090sMO
    public final void uw(final int i, IBattleBanUserInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AnonymousClass1790 anonymousClass1790 = (AnonymousClass1790) this.e;
        if (anonymousClass1790 != 0) {
            anonymousClass1790.LJI(data, new Function0() { // from class: X.1773
                /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invoke() {
                    /*
                        r9 = this;
                        X.178b r4 = r9.a
                        int r1 = r2
                        java.util.ArrayList<java.lang.Object> r0 = r4.k
                        java.lang.String r5 = "dataList"
                        r3 = 0
                        if (r0 != 0) goto Lf
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r3
                    Lf:
                        r0.remove(r1)
                        X.0XEz r0 = r4.j
                        if (r0 != 0) goto L1c
                        java.lang.String r0 = "mAdapter"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r0 = r3
                    L1c:
                        r0.notifyItemRemoved(r1)
                        java.util.ArrayList<java.lang.Object> r0 = r4.k
                        if (r0 != 0) goto L27
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r3
                    L27:
                        boolean r0 = r0.isEmpty()
                        r2 = 0
                        r1 = 1
                        if (r0 != 0) goto L4d
                        java.util.ArrayList<java.lang.Object> r0 = r4.k
                        if (r0 != 0) goto L37
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r3
                    L37:
                        int r0 = r0.size()
                        if (r0 != r1) goto L67
                        java.util.ArrayList<java.lang.Object> r0 = r4.k
                        if (r0 != 0) goto L45
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r0 = r3
                    L45:
                        java.lang.Object r0 = r0.get(r2)
                        boolean r0 = r0 instanceof X.C210150175l
                        if (r0 == 0) goto L67
                    L4d:
                        r0 = 2131391789(0x7f0a752d, float:1.8404187E38)
                        android.view.View r1 = r4._$_findCachedViewById(r0)
                        if (r1 == 0) goto L5b
                        r0 = 8
                        r1.setVisibility(r0)
                    L5b:
                        r0 = 2131408692(0x7f0ab734, float:1.843847E38)
                        android.view.View r0 = r4._$_findCachedViewById(r0)
                        if (r0 == 0) goto L67
                        r0.setVisibility(r2)
                    L67:
                        int r1 = r4.g
                        r0 = 2
                        r7 = 1
                        r5 = 0
                        if (r1 != r0) goto L93
                        long r1 = X.AnonymousClass1768.LIZIZ()
                        long r1 = r1 - r7
                        int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                        if (r0 < 0) goto L7a
                        r5 = r1
                    L7a:
                        com.bytedance.tools.kcp.spongepreference.runtime.Preference r2 = X.AnonymousClass1768.LJJJJZI
                        kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1768.LIZ
                        r0 = 51
                        r1 = r1[r0]
                        java.lang.Long r0 = java.lang.Long.valueOf(r5)
                        r2.setValue(r3, r1, r0)
                    L89:
                        X.178U r0 = r4.n
                        if (r0 == 0) goto L90
                        r0.Tx()
                    L90:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L93:
                        long r1 = X.AnonymousClass1768.LIZ()
                        long r1 = r1 - r7
                        int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                        if (r0 < 0) goto L9d
                        r5 = r1
                    L9d:
                        com.bytedance.tools.kcp.spongepreference.runtime.Preference r2 = X.AnonymousClass1768.LJJJLIIL
                        kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1768.LIZ
                        r0 = 52
                        r1 = r1[r0]
                        java.lang.Long r0 = java.lang.Long.valueOf(r5)
                        r2.setValue(r3, r1, r0)
                        goto L89
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1773.invoke():java.lang.Object");
                }
            });
        }
        Map<String, String> mapGV = GV();
        mapGV.put("removed_anchor_id", String.valueOf(data.getUserId()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapGV);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_reject_pk_anchor_settings_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        if (C1641000shD.LIZ()) {
            i = R.id.uf3;
        } else {
            i = R.id.uf4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.f4401m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        this.k = new ArrayList<>();
        C849740XEz c849740XEz = new C849740XEz();
        this.j = c849740XEz;
        final int i2 = this.g;
        c849740XEz.LLLLJI(C1628080sMN.class, new C0XF0<C1628080sMN, C1628070sMM>(i2, this) { // from class: X.0sML
            public final int b;
            public final InterfaceC1628090sMO c;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.getClass();
            }

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = i2;
                this.c = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cfc, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1628070sMM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1628080sMN c1628080sMN) {
                String nickName;
                C1628070sMM holder = (C1628070sMM) viewHolder;
                C1628080sMN item = c1628080sMN;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                int i3 = this.b;
                holder.getClass();
                IBattleBanUserInfo iBattleBanUserInfo = item.LIZ;
                if (iBattleBanUserInfo != null) {
                    if (iBattleBanUserInfo.getAvatarThumb() != null) {
                        LiveImageUtils.LJJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.head_view), iBattleBanUserInfo.getAvatarThumb(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.head_view).getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.head_view).getHeight(), R.drawable.__res_0x7f086941);
                    } else {
                        ImageUtil.LJIILL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.head_view), R.drawable.__res_0x7f086941, -1, -1);
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._2r__res_0x7f0abaea);
                    IBattleBanUserInfo iBattleBanUserInfo2 = item.LIZ;
                    if (iBattleBanUserInfo2 == null || (nickName = iBattleBanUserInfo2.getNickName()) == null) {
                        nickName = "";
                    }
                    textView.setText(nickName);
                    if (i3 == 2) {
                        iBattleBanUserInfo.getAutoRemoveTime();
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._2wc_res_0x7f0abb91);
                        String str = new SimpleDateFormat("MM月dd日 HH:mm自动移出").format(new Date(iBattleBanUserInfo.getAutoRemoveTime() * 1000));
                        Intrinsics.checkNotNull(str);
                        textView2.setText(str);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._2wc_res_0x7f0abb91).setVisibility(0);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._2wc_res_0x7f0abb91).setVisibility(8);
                    }
                    int gender = iBattleBanUserInfo.getGender();
                    if (gender != 1) {
                        if (gender != 2) {
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.jw__res_0x7f0a4372)).setVisibility(8);
                        } else {
                            ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.jw__res_0x7f0a4372)).setImageResource(R.drawable.__res_0x7f086827);
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.jw__res_0x7f0a4372)).setVisibility(0);
                        }
                    } else {
                        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.jw__res_0x7f0a4372)).setImageResource(R.drawable.__res_0x7f086828);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.jw__res_0x7f0a4372)).setVisibility(0);
                    }
                    if (iBattleBanUserInfo.getRivalLivingRoomId() != 0) {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dl8)).setVisibility(0);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.pbm)).setVisibility(0);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_item_rank_top_on_going_hd.webp");
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                        ((DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.pbm)).setController(abstractDraweeControllerBuild);
                    } else {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dl8)).setVisibility(8);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.pbm)).setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._25s_res_0x7f0abd0d), new ACListenerS44S0200000_32(holder, iBattleBanUserInfo, 11));
                }
            }
        });
        C849740XEz c849740XEz2 = this.j;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz2 = null;
        }
        c849740XEz2.LLLLJI(C210150175l.class, new C210234178r());
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        C849740XEz c849740XEz3 = this.j;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz3 = null;
        }
        recyclerView.setAdapter(c849740XEz3);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemViewCacheSize(8);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).addOnScrollListener(new ASListenerS31S0100000_43(this, 5));
        ImageLoader.LJIIJ((HSImageView) _$_findCachedViewById(R.id.hoc), this.o);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(GV());
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_reject_pk_anchor_settings_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            super.onViewCreated(view, bundle);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bc2, viewGroup, false);
    }
}
