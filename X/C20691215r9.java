package X;

import Y.AComparatorS92S0000000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ILiveShareService;
import com.ss.android.ugc.aweme.share.LiveShareService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20691215r9 extends C1408940mev {
    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void shareActivity(Context context, Map<String, Object> map, C14NT c14nt) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final JSONObject getTcActivitySettings() {
        return new JSONObject();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final boolean isNightMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final boolean enableFilterBusinessAccount() {
        FriendsDailyUtils.INSTANCE.getClass();
        return FriendsDailyUtils.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final Bitmap getPublishCover() {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && orNull.publishService() != null) {
            IAVPublishService iAVPublishServicePublishService = orNull.publishService();
            if (!C410370FwG.LIZ(iAVPublishServicePublishService.getAllPublishModel())) {
                return iAVPublishServicePublishService.getCover(iAVPublishServicePublishService.getAllPublishModel().get(0));
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final Pair<Boolean, String> getSharePanelMoreText() {
        String strLIZ;
        if (Boolean.TRUE.equals(ImSharePanelMoreBtnExp.LIZ().LIZJ())) {
            strLIZ = ImSharePanelMoreBtnExp.LIZ().LIZ();
        } else {
            strLIZ = "";
        }
        return new Pair<>(ImSharePanelMoreBtnExp.LIZ().LIZJ(), strLIZ);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final C1585380rFV getContactUserById(String str) {
        IMConversation iMConversationLJJIZ = IMProxy.get().getShareService().LJJIZ(str);
        if (iMConversationLJJIZ != null) {
            return C2251271CxG.LIZ(iMConversationLJJIZ);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final String getIMContactConversationId(C1585380rFV c1585380rFV) {
        Object obj = c1585380rFV.LIZ;
        if (obj instanceof IMContact) {
            return IMProxy.get().getContactService().LJJIJIIJI((IMContact) obj);
        }
        return "";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final Map<String, String> getToUserConversationId(C1585380rFV c1585380rFV) {
        Object obj = c1585380rFV.LIZ;
        HashMap map = new HashMap();
        if (obj instanceof IMUser) {
            map.put("to_user_id", String.valueOf(((IMUser) obj).getUid()));
        } else if (obj instanceof IMConversation) {
            map.put("conversation_id", String.valueOf(((IMConversation) obj).getConversationId()));
            return map;
        }
        return map;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void removeExternalDataSource(List<Integer> list) {
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && !C410370FwG.LIZ(list)) {
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        arrayList.add("live_fans_group_list");
                    }
                } else {
                    arrayList.add("live_fans_list");
                }
            }
            iIMService.getShareService().removeExternalDataSource(arrayList);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void addExternalDataSource(List<C1419090mvI> list) {
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && !C410370FwG.LIZ(list)) {
            ArrayList arrayList = new ArrayList();
            for (final C1419090mvI c1419090mvI : list) {
                int i = c1419090mvI.LIZ;
                if (i != 1) {
                    if (i == 2) {
                        Collections.sort(c1419090mvI.LIZIZ, new AComparatorS92S0000000_42(2));
                        arrayList.add(new AbstractC391050FEu(c1419090mvI) { // from class: X.0mvK
                            public final List<ExternalContactData> LIZIZ;

                            @Override // X.AbstractC391050FEu
                            public final List<ExternalContactData> LIZ(boolean z) {
                                return this.LIZIZ;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("live_fans_group_list");
                                Intrinsics.checkNotNullParameter(c1419090mvI, "liveFansDataSource");
                                List<C1415470mpS> list2 = c1419090mvI.LIZIZ;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                for (C1415470mpS c1415470mpS : list2) {
                                    arrayList2.add(new ExternalContactData(c1415470mpS.LIZ, Long.valueOf(c1415470mpS.LIZIZ), c1415470mpS.LIZJ, Long.valueOf(c1415470mpS.LIZLLL)));
                                }
                                this.LIZIZ = arrayList2;
                            }
                        });
                    }
                } else {
                    if (!C410370FwG.LIZ(c1419090mvI.LIZJ)) {
                        Collections.sort(c1419090mvI.LIZJ, new AComparatorS92S0000000_42(2));
                    }
                    Collections.sort(c1419090mvI.LIZJ, new AComparatorS92S0000000_42(2));
                    arrayList.add(new AbstractC391050FEu(c1419090mvI) { // from class: X.0mvL
                        public final List<ExternalContactData> LIZIZ;
                        public final List<ExternalContactData> LIZJ;

                        @Override // X.AbstractC391050FEu
                        public final List<ExternalContactData> LIZ(boolean z) {
                            if (!z) {
                                Collections.sort(this.LIZJ, new Comparator() { // from class: X.16Mq
                                    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
                                    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
                                    @Override // java.util.Comparator
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final int compare(java.lang.Object r12, java.lang.Object r13) {
                                        /*
                                            r11 = this;
                                            com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData r12 = (com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData) r12
                                            com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData r13 = (com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData) r13
                                            java.util.Map r0 = r12.getExtra()
                                            java.lang.String r3 = "live_score"
                                            r1 = 0
                                            if (r0 == 0) goto Ld6
                                            java.lang.Object r2 = r0.get(r3)
                                        L11:
                                            boolean r0 = r2 instanceof java.lang.Float
                                            if (r0 == 0) goto Ld3
                                            java.lang.Float r2 = (java.lang.Float) r2
                                        L17:
                                            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
                                            if (r2 == 0) goto Lcf
                                            float r9 = r2.floatValue()
                                        L1f:
                                            java.util.Map r0 = r13.getExtra()
                                            if (r0 == 0) goto L29
                                            java.lang.Object r1 = r0.get(r3)
                                        L29:
                                            boolean r0 = r1 instanceof java.lang.Float
                                            if (r0 == 0) goto L35
                                            java.lang.Float r1 = (java.lang.Float) r1
                                            if (r1 == 0) goto L35
                                            float r10 = r1.floatValue()
                                        L35:
                                            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                                            java.lang.String r2 = ""
                                            r8 = 0
                                            if (r0 == 0) goto Lcd
                                            com.ss.android.ugc.aweme.im.service.IImUserActiveService r1 = r0.getUserActiveStatusService()
                                            if (r1 == 0) goto Lcd
                                            java.lang.String r0 = r12.getSecUid()
                                            if (r0 != 0) goto L4b
                                            r0 = r2
                                        L4b:
                                            kotlin.Pair r0 = r1.LJIIIIZZ(r0)
                                            if (r0 == 0) goto Lcd
                                            java.lang.Object r0 = r0.getFirst()
                                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                                            boolean r7 = r0.booleanValue()
                                        L5b:
                                            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                                            if (r0 == 0) goto Lcb
                                            com.ss.android.ugc.aweme.im.service.IImUserActiveService r1 = r0.getUserActiveStatusService()
                                            if (r1 == 0) goto Lcb
                                            java.lang.String r0 = r13.getSecUid()
                                            if (r0 == 0) goto L6e
                                            r2 = r0
                                        L6e:
                                            kotlin.Pair r0 = r1.LJIIIIZZ(r2)
                                            if (r0 == 0) goto Lcb
                                            java.lang.Object r0 = r0.getFirst()
                                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                                            boolean r6 = r0.booleanValue()
                                        L7e:
                                            X.16Ms r5 = new com.bytedance.android.livesdk.config.SSettingKey<X.C20805016Mr>() { // from class: X.16Ms
                                                static {
                                                    /*
                                                        X.16Ms r0 = new X.16Ms
                                                        r0.<init>()
                                                        
                                                        // error: 0x0005: SPUT (r0 I:X.16Ms) X.16Ms.LIZ X.16Ms
                                                        return
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: X.C20805116Ms.<clinit>():void");
                                                }

                                                {
                                                    /*
                                                        r4 = this;
                                                        X.16Mr r3 = new X.16Mr
                                                        r3.<init>()
                                                        X.16Mr r2 = new X.16Mr
                                                        r2.<init>()
                                                        java.lang.String r1 = "live_share_panel_im_data_sort_config"
                                                        java.lang.String r0 = "主播分享优化权重配置"
                                                        r4.<init>(r1, r0, r3, r2)
                                                        return
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: X.C20805116Ms.<init>():void");
                                                }
                                            }
                                            java.lang.Object r0 = r5.getValue()
                                            X.16Mr r0 = (X.C20805016Mr) r0
                                            float r4 = r0.LIZIZ()
                                            r3 = 1065353216(0x3f800000, float:1.0)
                                            float r9 = r9 + r3
                                            float r4 = r4 * r9
                                            r0 = 2
                                            float r2 = (float) r0
                                            float r4 = r4 / r2
                                            java.lang.Object r0 = r5.getValue()
                                            X.16Mr r0 = (X.C20805016Mr) r0
                                            float r1 = r0.LIZ()
                                            if (r7 == 0) goto Lc9
                                            r0 = 1065353216(0x3f800000, float:1.0)
                                        L9f:
                                            float r1 = r1 * r0
                                            float r4 = r4 + r1
                                            java.lang.Object r0 = r5.getValue()
                                            X.16Mr r0 = (X.C20805016Mr) r0
                                            float r1 = r0.LIZIZ()
                                            float r10 = r10 + r3
                                            float r1 = r1 * r10
                                            float r1 = r1 / r2
                                            java.lang.Object r0 = r5.getValue()
                                            X.16Mr r0 = (X.C20805016Mr) r0
                                            float r0 = r0.LIZ()
                                            if (r6 != 0) goto Lbb
                                            r3 = 0
                                        Lbb:
                                            float r0 = r0 * r3
                                            float r1 = r1 + r0
                                            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                                            if (r0 >= 0) goto Lc3
                                            r8 = 1
                                        Lc2:
                                            return r8
                                        Lc3:
                                            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                                            if (r0 <= 0) goto Lc2
                                            r8 = -1
                                            return r8
                                        Lc9:
                                            r0 = 0
                                            goto L9f
                                        Lcb:
                                            r6 = 0
                                            goto L7e
                                        Lcd:
                                            r7 = 0
                                            goto L5b
                                        Lcf:
                                            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
                                            goto L1f
                                        Ld3:
                                            r2 = r1
                                            goto L17
                                        Ld6:
                                            r2 = r1
                                            goto L11
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C20804916Mq.compare(java.lang.Object, java.lang.Object):int");
                                    }
                                });
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(this.LIZJ);
                            List<ExternalContactData> list2 = this.LIZIZ;
                            if (list2 != null) {
                                arrayList2.addAll(list2);
                            }
                            return arrayList2;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            ArrayList arrayList2;
                            super("live_fans_list");
                            Intrinsics.checkNotNullParameter(c1419090mvI, "liveFansDataSource");
                            List<C1415470mpS> list2 = c1419090mvI.LIZJ;
                            if (list2 != null) {
                                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                for (C1415470mpS c1415470mpS : list2) {
                                    arrayList2.add(new ExternalContactData(c1415470mpS.LIZ, Long.valueOf(c1415470mpS.LIZIZ), c1415470mpS.LIZJ, Long.valueOf(c1415470mpS.LIZLLL)));
                                }
                            } else {
                                arrayList2 = null;
                            }
                            this.LIZIZ = arrayList2;
                            List<C1415470mpS> list3 = c1419090mvI.LIZIZ;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            for (C1415470mpS c1415470mpS2 : list3) {
                                arrayList3.add(new ExternalContactData(c1415470mpS2.LIZ, Long.valueOf(c1415470mpS2.LIZIZ), c1415470mpS2.LIZJ, Long.valueOf(c1415470mpS2.LIZLLL)));
                            }
                            this.LIZJ = arrayList3;
                        }
                    });
                }
            }
            iIMService.getShareService().addExternalDataSource(arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    @Override // com.bytedance.android.livehostapi.business.IHostShare
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1259104pW addSharePostscriptComponent(com.bytedance.android.livehostapi.business.shareinter.LiveIMSharePostscriptConfig r7) {
        /*
            r6 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0y2X r4 = new X.0y2X
            r4.<init>()
            r7.getClass()
            r5 = 0
            r4.LJIILIIL = r5
            android.view.ViewGroup r0 = r7.LIZIZ
            r4.LIZ = r0
            com.ss.android.ugc.aweme.im.share.api.postscriptpanel.SharePanelType r1 = com.ss.android.ugc.aweme.im.share.api.postscriptpanel.SharePanelType.SHARE_LIVE_PANEL
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.LJIIZILJ = r1
            androidx.fragment.app.Fragment r0 = r7.LIZJ
            r4.LIZIZ = r0
            com.bytedance.android.livehostapi.business.depend.share.ShareParams r3 = r7.LIZLLL
            android.app.Activity r1 = r7.LIZ
            r2 = 0
            if (r3 == 0) goto L77
            com.ss.android.ugc.aweme.share.ILiveShareService r0 = com.ss.android.ugc.aweme.share.LiveShareService.createILiveShareServicebyMonsterPlugin(r2)
            if (r0 == 0) goto L75
            X.14NO r1 = r0.parseLive(r3, r1)
        L32:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = (com.ss.android.ugc.aweme.sharer.ui.SharePackage) r1
        L38:
            r4.LIZJ = r1
            boolean r0 = r7.LJ
            r4.LIZLLL = r0
            boolean r0 = r7.LJFF
            r4.LJ = r0
            boolean r0 = r7.LJI
            r4.LJFF = r0
            boolean r0 = r7.LJII
            r4.LJI = r0
            boolean r0 = r7.LJIIIIZZ
            r4.LJII = r0
            X.0y6I r0 = r7.LJIIIZ
            if (r0 == 0) goto L57
            X.0y6H r5 = new X.0y6H
            r5.<init>()
        L57:
            r4.LJIIIZ = r5
            r4.LJIIJJI = r2
            int r0 = r7.LJIIJ
            r4.LJIIL = r0
            X.0y2Y r1 = r4.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r0 = r0.getShareService()
            X.0eMg r1 = r0.LJII(r1)
            X.04pV r0 = new X.04pV
            r0.<init>(r1)
            return r0
        L75:
            r1 = r5
            goto L32
        L77:
            r1 = r5
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20691215r9.addSharePostscriptComponent(com.bytedance.android.livehostapi.business.shareinter.LiveIMSharePostscriptConfig):X.04pW");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    @Override // com.bytedance.android.livehostapi.business.IHostShare
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addShareContactsListComponent(com.bytedance.android.livehostapi.business.shareinter.LiveIMShareTitleWithConListConfig r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0eAJ r5 = new X.0eAJ
            r5.<init>()
            boolean r0 = r7.LJIIIZ
            r5.LJIILLIIL = r0
            X.0eAM r3 = new X.0eAM
            r3.<init>()
            android.app.Activity r0 = r7.LIZ
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131103987(0x7f0610f3, float:1.7820456E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r1)
            r3.LIZ = r0
            android.app.Activity r0 = r7.LIZ
            android.content.res.Resources r0 = r0.getResources()
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r1)
            X.0eAL r1 = new X.0eAL
            r1.<init>()
            int r0 = r3.LIZ
            r1.LIZ = r0
            r1.LIZIZ = r2
            r5.LJIJI = r1
            android.view.ViewGroup r0 = r7.LIZIZ
            r5.LIZ = r0
            androidx.fragment.app.Fragment r0 = r7.LIZJ
            r5.LIZIZ = r0
            boolean r0 = r7.LIZLLL
            r5.LIZJ = r0
            com.bytedance.android.livehostapi.business.depend.share.ShareParams r4 = r7.LJ
            android.app.Activity r1 = r7.LIZ
            r3 = 0
            r2 = 0
            if (r4 == 0) goto La8
            com.ss.android.ugc.aweme.share.ILiveShareService r0 = com.ss.android.ugc.aweme.share.LiveShareService.createILiveShareServicebyMonsterPlugin(r2)
            if (r0 == 0) goto La6
            X.14NO r1 = r0.parseLive(r4, r1)
        L57:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = (com.ss.android.ugc.aweme.sharer.ui.SharePackage) r1
        L5d:
            r5.LIZLLL = r1
            boolean r0 = r7.LJFF
            r5.LJ = r0
            r5.LJFF = r2
            r5.LJI = r2
            X.15rA r0 = r7.LJI
            if (r0 == 0) goto L7e
            X.0eAF r0 = new X.0eAF
            r0.<init>()
            r0.LIZIZ = r2
            r0.LIZJ = r2
            r0.LIZ = r3
            X.0eAE r0 = r0.LIZ()
            if (r0 == 0) goto L7e
            r5.LJII = r0
        L7e:
            X.15rD r1 = r7.LJII
            if (r1 == 0) goto L89
            X.15rC r0 = new X.15rC
            r0.<init>()
            r5.LJIIIIZZ = r0
        L89:
            X.0y6G r0 = r7.LJIIIIZZ
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.live.livehostimpl.sharehelper.LiveIMShareTitleWithConListConfigHelper$toIImShareCallback$1 r3 = new com.ss.android.ugc.aweme.live.livehostimpl.sharehelper.LiveIMShareTitleWithConListConfigHelper$toIImShareCallback$1
            r3.<init>()
        L92:
            r5.LJIIIZ = r3
            r5.LJIIJJI = r2
            X.0eAC r1 = r5.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r0 = r0.getShareService()
            r0.LJFF(r1)
            return
        La6:
            r1 = r3
            goto L57
        La8:
            r1 = r3
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20691215r9.addShareContactsListComponent(com.bytedance.android.livehostapi.business.shareinter.LiveIMShareTitleWithConListConfig):void");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void cacheMob(Context context, Map map) {
        C1093580eSH.LIZIZ.LJFF().cacheMob(context, map);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final View getQuickRecordWatermark(Context context, String str) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d229e, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1hf_res_0x7f0ab2eb)).setText(str);
        return viewInflate;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final View getQuickShotWatermark(Context context, String str) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d229e, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1hf_res_0x7f0ab2eb)).setText(str);
        return viewInflate;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final boolean isShareAvailable(String str, Activity activity) {
        InterfaceC1094210eTI interfaceC1094210eTIKeyToChannel = LiveShareService.createILiveShareServicebyMonsterPlugin(false).keyToChannel(str, activity);
        if (interfaceC1094210eTIKeyToChannel == null || !interfaceC1094210eTIKeyToChannel.isInstalled(activity)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void shareText2FansGroup(String str, String str2) {
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            iIMService.getMessageService().LJIIJJI(str, str2);
        }
    }

    public static int LIZIZ(C1415470mpS o1, C1415470mpS o2) {
        Float f;
        float fFloatValue;
        Float f2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        Object obj = o1.LIZ.get("live_score");
        if (obj instanceof Float) {
            f = (Float) obj;
        } else {
            f = null;
        }
        float fFloatValue2 = -1.0f;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        Object obj2 = o2.LIZ.get("live_score");
        if ((obj2 instanceof Float) && (f2 = (Float) obj2) != null) {
            fFloatValue2 = f2.floatValue();
        }
        if (fFloatValue < fFloatValue2) {
            return 1;
        }
        if (fFloatValue > fFloatValue2) {
            return -1;
        }
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final boolean directJsbShare(Context context, JSONObject jSONObject, InterfaceC20731915xi interfaceC20731915xi) {
        return ShareDependServiceImpl.LJJLIIIJ().LJJJJL(new WeakReference<>(context), jSONObject, interfaceC20731915xi);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void getQrCodeInfo(int i, String str, Function1<String, Unit> function1) {
        ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
        if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin != null) {
            iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.getQrCodeUrl(i, str, function1);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void shareDirect(Activity activity, ShareParams shareParams, C14NT c14nt) {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().shareDirect(activity, shareParams, c14nt);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void showNewShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt) {
        ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
        if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin != null && shareParams != null) {
            iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.shareLiveNew(activity, shareParams, c14nt);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void shareVideo2FansGroups(List<String> list, List<String> list2, Function1<String, Unit> function1) {
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && list != null && list2 != null) {
            iIMService.getShareService().LJJJJLI(list, list2, function1);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void showShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt) {
        ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
        if (shareParams != null && shareParams.getLiveWebShareParams() != null) {
            iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.shareWeb(activity, shareParams.getLiveWebShareParams(), c14nt);
        } else {
            if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin == null || shareParams == null) {
                return;
            }
            iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.shareLive(activity, shareParams, c14nt);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void showReportDialog(Activity activity, ShareParams shareParams, String str) {
        if (shareParams != null) {
            String strValueOf = String.valueOf(shareParams.getReportObjectId());
            String strValueOf2 = String.valueOf(shareParams.getReportOwnerId());
            HashMap map = new HashMap(1);
            map.put("room_id", String.valueOf(shareParams.getRoomId()));
            LiveHostOuterService.LJ().LJJJJ(activity, str, strValueOf, strValueOf2, map);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void share(Activity activity, ShareParams shareParams, C14NT c14nt) {
        C14NO live;
        EnterRelationParams enterRelationParamsConvertToEnterRelationParams;
        ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
        if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin != null) {
            live = iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.parseLive(shareParams, activity);
        } else {
            live = null;
        }
        if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin == null) {
            C1EWF.LIZIZ(6, "LiveHostShare", "share: shareService is null");
            c14nt.LIZ(new Throwable());
            return;
        }
        if (TextUtils.equals(shareParams.getPlatform(), iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.getChannelKey(C14NC.LIZ))) {
            enterRelationParamsConvertToEnterRelationParams = iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.convertToEnterRelationParams(activity, live, shareParams);
        } else {
            enterRelationParamsConvertToEnterRelationParams = null;
        }
        InterfaceC1094210eTI interfaceC1094210eTIKeyToChannel = iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.keyToChannel(shareParams.getPlatform(), activity, enterRelationParamsConvertToEnterRelationParams, null);
        if (interfaceC1094210eTIKeyToChannel == null) {
            C1EWF.LIZIZ(6, "LiveHostShare", "share: channel is null");
        } else if (live.intercept(interfaceC1094210eTIKeyToChannel, activity) || interfaceC1094210eTIKeyToChannel.LJI(activity, live.selectContent(interfaceC1094210eTIKeyToChannel))) {
            c14nt.onSuccess(shareParams.getPlatform(), "link");
            return;
        }
        c14nt.LIZ(new Throwable());
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void getQrCodeFromUrl(int i, String str, String str2, Function1<String, Unit> function1) {
        ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
        if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin != null) {
            iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.getQrCodeUrlFromUrl(i, str, str2, function1);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostShare
    public final void shareLive(Context context, C1585380rFV c1585380rFV, final ShareParams shareParams, final C14NT c14nt) {
        Object live;
        ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
        IMContact iMContact = null;
        if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin != null) {
            live = iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.parseLive(shareParams, context);
        } else {
            live = null;
        }
        IExternalShareService shareService = IMProxy.get().getShareService();
        Object obj = c1585380rFV.LIZ;
        if (obj instanceof IMContact) {
            iMContact = (IMContact) obj;
        }
        shareService.LJJIJ(context, iMContact, (SharePackage) live, new Callback<Boolean>() { // from class: X.14NZ
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Boolean bool) {
                if (bool.booleanValue()) {
                    c14nt.onSuccess(shareParams.getPlatform(), MiPushCommandMessage.KEY_COMMAND);
                } else {
                    c14nt.LIZ(new Throwable());
                }
            }
        });
    }
}
