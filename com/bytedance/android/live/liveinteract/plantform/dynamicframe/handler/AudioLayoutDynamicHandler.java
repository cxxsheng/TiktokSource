package com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler;

import X.AbstractC312010C4u;
import X.C0C3W;
import X.C0Q2H;
import X.C0Q5V;
import X.C0QGB;
import X.C0QGC;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312020C4v;
import X.C668030Q2c;
import X.C668340Q3h;
import X.InterfaceC1162204Zt;
import X.InterfaceC671650QGa;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.PointOrNumberDeserializer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS144S1200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class AudioLayoutDynamicHandler extends AbstractC312010C4u {
    public boolean LIZLLL;
    public Function0<Unit> LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioLayoutDynamicHandler(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [T, kotlin.jvm.internal.ALambdaS144S1200000_15] */
    public final void LJI(C668030Q2c updateStatus, C0C3W updateCallback) {
        String asString;
        String asString2;
        InterfaceC671650QGa interactAnimationService;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            return;
        }
        int i = C0Q2H.LIZ[updateStatus.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                boolean z = false;
                Integer numLJI = C309430Bxq.LJI();
                IRoom value = null;
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                }
                if (C668340Q3h.LJIIIIZZ(numLJI, 0, value)) {
                    JsonElement jsonElement = jsonObject.get("type");
                    if (jsonElement != null) {
                        asString = jsonElement.getAsString();
                    } else {
                        asString = null;
                    }
                    JsonElement jsonElement2 = jsonObject.get("key");
                    if (jsonElement2 != null) {
                        asString2 = jsonElement2.getAsString();
                    } else {
                        asString2 = null;
                    }
                    JsonElement jsonElement3 = jsonObject.get("is_change_center");
                    if (jsonElement3 != null) {
                        jsonElement3.getAsString();
                    }
                    if (Intrinsics.areEqual(asString, "start")) {
                        JsonObject jsonObject2 = new JsonObject();
                        C0QGB.LJJJI.getClass();
                        C0QGB c0qgbLIZ = C0QGC.LIZ();
                        if (c0qgbLIZ != null && c0qgbLIZ.P3("")) {
                            z = true;
                        }
                        if (z) {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = new ALambdaS144S1200000_15(this, (AudioLayoutDynamicHandler) asString2, (String) objectRef, (Ref.ObjectRef<Function0<Unit>>) 1);
                            C0QGB c0qgbLIZ2 = C0QGC.LIZ();
                            if (c0qgbLIZ2 != null) {
                                c0qgbLIZ2.o6((Function0) objectRef.element);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Lynx-3d兼容-灵活布局动画到来，但3d动画播放中，等待3d动画播完... layoutManager=");
                            sb.append(this);
                            ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
                            jsonObject2.addProperty("is_playing", Boolean.TRUE);
                            C312020C4v.LIZ(updateCallback, jsonObject2);
                            return;
                        }
                        ALogger.i("MultiLinkDynamicWidget", "Lynx-3d兼容-开始执行动画灵活布局动画");
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && (interactAnimationService = iInteractService.getInteractAnimationService()) != null) {
                            interactAnimationService.LIZLLL(4);
                        }
                        this.LIZLLL = true;
                        jsonObject2.addProperty("is_playing", Boolean.FALSE);
                        C312020C4v.LIZ(updateCallback, jsonObject2);
                        return;
                    }
                    if (Intrinsics.areEqual(asString, "stop")) {
                        this.LIZLLL = false;
                        ALogger.i("MultiLinkDynamicWidget", "灵活布局动画执行完毕");
                        Function0<Unit> function0 = this.LJ;
                        if (function0 != null) {
                            ALogger.i("MultiLinkDynamicWidget", "3d兼容-灵活布局动画队列为空，通知3d动画继续播放");
                            function0.invoke();
                        }
                    }
                }
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SEAT_ANIMATE ");
            sb2.append(updateStatus.LIZLLL);
            ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(Object.class, new PointOrNumberDeserializer());
            this.LIZIZ.lambda$put$1("data_dynamic_island_layout_animte", GsonProtectorUtils.fromJson(gsonBuilder.create(), (JsonElement) updateStatus.LIZLLL, C0Q5V.class));
        }
        LJ(updateCallback, null);
    }
}
