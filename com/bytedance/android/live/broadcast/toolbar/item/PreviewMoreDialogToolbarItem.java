package com.bytedance.android.live.broadcast.toolbar.item;

import X.C0E5W;
import X.C1409110mfC;
import X.C1438120nPz;
import X.C1441520nVT;
import X.C1443980nZR;
import X.C1463580o53;
import X.C2238741Cd3;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1443380nYT;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarMoreDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class PreviewMoreDialogToolbarItem extends PreviewSimpleToolbarItem {
    public static final String R = new SSettingKey<String>() { // from class: X.0ZMp
    }.getValue();
    public final StartLiveViewModel L;
    public final PreviewToolbarDataContext M;
    public final Context N;

    /* renamed from: O, reason: collision with root package name */
    public final ArrayList<String> f5647O;
    public Disposable P;
    public boolean Q;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        Disposable disposable = this.P;
        if (disposable != null) {
            disposable.dispose();
        }
        this.P = null;
        this.Q = false;
    }

    public final boolean LJJIIJZLJL() {
        RoomCreateInfo value;
        C1463580o53 c1463580o53;
        if (!C1409110mfC.LIZJ.booleanValue() || (value = this.M.a.kl1().getValue()) == null || (c1463580o53 = value.W) == null) {
            return false;
        }
        return c1463580o53.d;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final boolean LJII() {
        CommonDot dot;
        List<RoomCreateInfo.GroupConfig> list;
        CommonDot dot2;
        if (!super.LJII()) {
            ItemDotInfo itemDotInfo = this.h.u;
            if (itemDotInfo != null && (dot = itemDotInfo.getDot()) != null && dot.getAppearMode() == 1 && (list = this.h.n) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<RoomCreateInfo.ConfigItem> list2 = ((RoomCreateInfo.GroupConfig) it.next()).b;
                    if (list2 != null) {
                        for (RoomCreateInfo.ConfigItem configItem : list2) {
                            InterfaceC1443380nYT broadcastDotManager = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getBroadcastDotManager();
                            ItemDotInfo itemDotInfo2 = configItem.u;
                            if (itemDotInfo2 != null) {
                                dot2 = itemDotInfo2.getDot();
                            } else {
                                dot2 = null;
                            }
                            if (broadcastDotManager.LIZ(dot2)) {
                            }
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        Object objCreateFailure;
        String str;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        super.LJJIFFI();
        if (this.N instanceof FragmentActivity) {
            String str2 = this.h.a;
            boolean z = true;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                Context context = this.N;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                try {
                    RoomCreateInfo.ConfigItem configItem = this.h;
                    T asString = 0;
                    asString = 0;
                    asString = 0;
                    asString = 0;
                    asString = 0;
                    asString = 0;
                    if (configItem != null && (str = configItem.q) != null) {
                        if (str.length() <= 0) {
                            z = false;
                        }
                        if (Boolean.valueOf(z).booleanValue() && (jsonElement = C0E5W.LIZLLL.parse(str)) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("up_right_scheme")) != null) {
                            asString = jsonElement2.getAsString();
                        }
                    }
                    objectRef.element = asString;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro.to.it.pre144", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALogger.e("PreviewMoreDialogToolbarItem", thM1869exceptionOrNullimpl.getMessage());
                }
                PreviewToolbarMoreDialog previewToolbarMoreDialog = new PreviewToolbarMoreDialog();
                RoomCreateInfo.ConfigItem configItem2 = this.h;
                previewToolbarMoreDialog.show(supportFragmentManager, configItem2.a, configItem2.f5577m, this.M, (String) objectRef.element);
            }
        }
        if (this.w) {
            if (LJJIIJZLJL() && this.f5647O.contains("RED_ENVELOPE")) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_MORE_ANCHOR_RED_PACKET_RED_POINT_SHOWED;
                if (!pluginProperty.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                }
            }
            if (this.f5647O.contains("LANDSCAPE_CREATE")) {
                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_PREVIEW_MORE_ANCHOR_VERTICAL_LANDSCAPE_RED_POINT_SHOWED;
                if (!pluginProperty2.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty2, Boolean.TRUE);
                }
            }
            LJIILL(false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(androidx.recyclerview.widget.RecyclerView.ViewHolder r22) {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.item.PreviewMoreDialogToolbarItem.LJJIIJ(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public final void LJJIIZ(final C1443980nZR c1443980nZR, final String str, final long j) {
        View itemView = c1443980nZR.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C2238741Cd3.LIZ(itemView, new Function0<Unit>() { // from class: com.bytedance.android.live.broadcast.toolbar.item.PreviewMoreDialogToolbarItem$showMorePopUp$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                new C1438120nPz().LIZ(c1443980nZR.itemView, j, str);
                return Unit.INSTANCE;
            }
        });
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_more_entrance_bubble_show", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", C1441520nVT.LIZLLL()), TuplesKt.to("enter_page", "live_take_page"), TuplesKt.to("bubble_type", "new_interact_gift"), TuplesKt.to("live_type", C1441520nVT.LJII(this.d))), C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewMoreDialogToolbarItem(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.ConfigItem r12, com.bytedance.android.live.broadcast.preview.StartLiveViewModel r13, com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext r14, android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.item.PreviewMoreDialogToolbarItem.<init>(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem, com.bytedance.android.live.broadcast.preview.StartLiveViewModel, com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext, android.content.Context):void");
    }
}
