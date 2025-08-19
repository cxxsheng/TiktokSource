package Y;

import X.C0XNL;
import X.C1298460jmj;
import X.C1306370jzU;
import X.C1307660k1Z;
import X.C1309370k4K;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1344260kyb;
import X.C1344280kyd;
import X.C500380Jd3;
import X.CallableC1347390l3e;
import X.InterfaceC1342010kuy;
import X.InterfaceC1343590kxW;
import X.InterfaceC1344270kyc;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.PhotoTemplate;
import com.ss.android.ugc.aweme.search.mob.ShootMobEvent;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public class ACListenerS16S0201000_28 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$1(ACListenerS16S0201000_28 aCListenerS16S0201000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS16S0201000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0201000_28.class.getName());
            LIZ$0(aCListenerS16S0201000_28, view);
        }
    }

    public static final void onClick$2(ACListenerS16S0201000_28 aCListenerS16S0201000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS16S0201000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0201000_28.class.getName());
            LIZ$1(aCListenerS16S0201000_28, view);
        }
    }

    public static final void onClick$3(ACListenerS16S0201000_28 aCListenerS16S0201000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS16S0201000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0201000_28.class.getName());
            LIZ$2(aCListenerS16S0201000_28, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS16S0201000_28 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS16S0201000_28.LIZ$0(Y.ACListenerS16S0201000_28, android.view.View):void");
    }

    public static void LIZ$1(ACListenerS16S0201000_28 aCListenerS16S0201000_28, View view) {
        String simpleName;
        TeenAlbumInfo teenAlbumInfo;
        aCListenerS16S0201000_28.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (teenAlbumInfo = (TeenAlbumInfo) aCListenerS16S0201000_28.l0) != null && (!TextUtils.isEmpty(teenAlbumInfo.getAlbumId()))) {
            TeenAlbumInfo teenAlbumInfo2 = (TeenAlbumInfo) aCListenerS16S0201000_28.l0;
            int i = aCListenerS16S0201000_28.i2;
            HashMap<String, String> map = ((C1307660k1Z) aCListenerS16S0201000_28.l1).w;
            if (teenAlbumInfo2 != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("event_page", "last_page");
                eventMapBuilderNewBuilder.appendParam("enter_from", "last_page");
                eventMapBuilderNewBuilder.appendParam("album_id", teenAlbumInfo2.getAlbumId());
                eventMapBuilderNewBuilder.appendParam("album_title", teenAlbumInfo2.getTitle());
                eventMapBuilderNewBuilder.appendParam("rank", i);
                eventMapBuilderNewBuilder.appendParam("source", C1309370k4K.LJIIIIZZ(teenAlbumInfo2));
                eventMapBuilderNewBuilder.appendParam("album_cover_type", C1306370jzU.LIZ(teenAlbumInfo2));
                eventMapBuilderNewBuilder.appendParam("album_label_type", C1306370jzU.LIZIZ(teenAlbumInfo2));
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                Intrinsics.checkNotNull(mapBuilder);
                c1298460jmj.onEvent("teen_album_click", mapBuilder);
            }
            C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
            c1311270k7OLJFF.LIZIZ = "Feed";
            c1311270k7OLJFF.LIZJ = "Album";
            c1311270k7OLJFF.LJIIJJI = 0;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//teen_mode_only/album_detail");
            smartRouteBuildRoute.withParam("album_info", (Serializable) aCListenerS16S0201000_28.l0);
            smartRouteBuildRoute.withParam("enter_from", "last_page");
            smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "last_page")));
            smartRouteBuildRoute.withParam("pass_through_mob_map", ((C1307660k1Z) aCListenerS16S0201000_28.l1).w);
            smartRouteBuildRoute.withParam("special_from", ((C1307660k1Z) aCListenerS16S0201000_28.l1).x);
            smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
            smartRouteBuildRoute.open();
            Function0<Unit> function0 = ((C1307660k1Z) aCListenerS16S0201000_28.l1).z;
            if (function0 != null) {
                function0.invoke();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0201000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.ada.TeenAlbumRecommendAdapter$onBindBasicViewHolder$1", "com_ss_android_ugc_aweme_teen_albumfeed_ui_adapter_TeenAlbumRecommendAdapter$onBindBasicViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$0(ACListenerS16S0201000_28 aCListenerS16S0201000_28, View view) {
        C1344260kyb c1344260kyb = (C1344260kyb) aCListenerS16S0201000_28.l0;
        InterfaceC1344270kyc interfaceC1344270kyc = (InterfaceC1344270kyc) aCListenerS16S0201000_28.l1;
        int i = aCListenerS16S0201000_28.i2;
        c1344260kyb.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (c1344260kyb.e) {
                PhotoTemplate photoTemplate = (PhotoTemplate) interfaceC1344270kyc;
                final Context context = c1344260kyb.itemView.getContext();
                final String id = photoTemplate.id();
                int iMvType = photoTemplate.mvType();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(id, "id");
                RecordConfig.Builder builder = new RecordConfig.Builder();
                builder.creationId(C500380Jd3.LIZ());
                builder.enterFrom("search_mv");
                builder.shootWay("search_mv");
                builder.mvSource("general_search");
                builder.mvEnterAlbumMethod("general_search");
                builder.mvClickStartTime(System.currentTimeMillis());
                final RecordConfig recordConfigBuild = builder.build();
                if (iMvType == 12) {
                    ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncService("SearchInternal", new IExternalService.ServiceLoadCallback() { // from class: X.0KiI
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onDismiss() {
                            IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onFailed() {
                            IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onOK() {
                            IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                        }

                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            Intrinsics.checkNotNullParameter(service, "service");
                            IRecordService iRecordServiceRecordService = service.uiService().recordService();
                            Context context2 = context;
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            iRecordServiceRecordService.startTemplateChooseMedia((Activity) context2, id, recordConfigBuild);
                        }
                    });
                } else {
                    ShareExtServiceImpl.LJJIJL().LJII(context, 5, recordConfigBuild).LJII(iMvType, Integer.valueOf(iMvType), id, "search_mv");
                }
                ShootMobEvent shootMobEvent = new ShootMobEvent();
                shootMobEvent.LJJI("creation_id", UUID.randomUUID().toString());
                shootMobEvent.LJJI("mv_id", interfaceC1344270kyc.id());
                shootMobEvent.LJJJLZIJ("click_mv_publish");
                shootMobEvent.LJJIJIIJI("general_search");
                shootMobEvent.LJJI("shoot_way", "search_mv");
                shootMobEvent.LJJI("shoot_entrance", "search_mv");
                shootMobEvent.post();
            } else {
                ArrayList<String> arrayList = new ArrayList<>();
                if (interfaceC1344270kyc.isCombine() && !CollectionUtils.isEmpty(interfaceC1344270kyc.children())) {
                    arrayList.addAll(interfaceC1344270kyc.children());
                } else {
                    arrayList.add(interfaceC1344270kyc.id());
                }
                Context context2 = c1344260kyb.itemView.getContext();
                final C1344280kyd c1344280kyd = new C1344280kyd(c1344260kyb);
                Intrinsics.checkNotNullParameter(context2, "context");
                if (!CollectionUtils.isEmpty(arrayList)) {
                    InterfaceC1342010kuy interfaceC1342010kuyLIZIZ = ShareExtServiceImpl.LJJIJL().LIZIZ(context2, "search_prop", null);
                    interfaceC1342010kuyLIZIZ.setEnterFrom("search_result");
                    interfaceC1342010kuyLIZIZ.LJIIIZ(new InterfaceC1343590kxW() { // from class: X.0kya
                        @Override // X.InterfaceC1343590kxW
                        public final void LIZ(Effect effect, String str) {
                            String effectId;
                            InterfaceC1344310kyg interfaceC1344310kyg = c1344280kyd;
                            if (effect == null || (effectId = effect.getEffectId()) == null) {
                                effectId = "";
                            }
                            ((C1344280kyd) interfaceC1344310kyg).LIZ.getClass();
                            ShootMobEvent shootMobEvent2 = new ShootMobEvent();
                            shootMobEvent2.LJJI("creation_id", UUID.randomUUID().toString());
                            shootMobEvent2.LJJI("prop_id", effectId);
                            shootMobEvent2.LJJJLZIJ("click_prop_publish");
                            shootMobEvent2.LJJIJIIJI("general_search");
                            shootMobEvent2.LJJI("shoot_way", "search_prop");
                            shootMobEvent2.LJJI("shoot_entrance", "search_prop");
                            shootMobEvent2.post();
                        }
                    });
                    interfaceC1342010kuyLIZIZ.LJJIII(arrayList, null, false, false, false, false, null, null);
                }
            }
            Task.call(new CallableC1347390l3e(c1344260kyb, interfaceC1344270kyc, i, "click_shoot"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d1  */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0kk1, X.0kk3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS16S0201000_28 r20, final android.view.View r21) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS16S0201000_28.LIZ$2(Y.ACListenerS16S0201000_28, android.view.View):void");
    }

    public ACListenerS16S0201000_28(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
