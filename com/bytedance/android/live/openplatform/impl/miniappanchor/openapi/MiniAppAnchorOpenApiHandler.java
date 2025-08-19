package com.bytedance.android.live.openplatform.impl.miniappanchor.openapi;

import X.AbstractC1469030oDq;
import X.C1469020oDp;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.openapi.AbsOpenApiHandler;
import com.bytedance.android.livesdk.message.model.OpenCommentInfo;
import com.bytedance.android.livesdk.message.model.OpenFollowInfo;
import com.bytedance.android.livesdk.message.model.OpenGameCommentMessage;
import com.bytedance.android.livesdk.message.model.OpenGameFollowStatusMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MiniAppAnchorOpenApiHandler extends AbsOpenApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAnchorOpenApiHandler(final OpenPlatformContext openPlatformContext, final String appId) {
        super(openPlatformContext, appId);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        AbstractC1469030oDq<OpenGameFollowStatusMessage> abstractC1469030oDq = new AbstractC1469030oDq<OpenGameFollowStatusMessage>(openPlatformContext, appId) { // from class: X.0oJb
            public final String LIZLLL;
            public InterfaceC1469430oEU LJ;
            public final MessageType LJFF;

            @Override // X.AbstractC1469030oDq
            public final MessageType LIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1469030oDq
            public final void LIZIZ(IMessage iMessage) throws JSONException {
                InterfaceC1469430oEU interfaceC1469430oEU;
                String str;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                ShelfInfo value;
                ShelfMicroAppInfo shelfMicroAppInfo;
                OpenGameFollowStatusMessage message = (OpenGameFollowStatusMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                JSONArray jSONArray = new JSONArray();
                for (OpenFollowInfo openFollowInfo : message.a) {
                    for (C2423709Uy c2423709Uy : openFollowInfo.a) {
                        String str2 = c2423709Uy.a;
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
                            str = shelfMicroAppInfo.a;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str2, str)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("openUID", c2423709Uy.c);
                            jSONObject.put("secNickname", openFollowInfo.b);
                            jSONObject.put("secAvatarURL", openFollowInfo.c);
                            jSONObject.put("action", openFollowInfo.d);
                            jSONObject.put("timestamp", openFollowInfo.e);
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                if (jSONArray.length() != 0 && (interfaceC1469430oEU = this.LJ) != null) {
                    String str3 = this.LIZLLL;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("followInfoList", jSONArray);
                    interfaceC1469430oEU.LIZ(str3, "onReceiveAudiencesFollowAction", jSONObject2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(openPlatformContext);
                Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                Intrinsics.checkNotNullParameter(appId, "appId");
                this.LIZLLL = appId;
                OpenPlatformAnchorServiceImpl.Companion.getClass();
                this.LJ = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZJ.get();
                this.LJFF = MessageType.OPEN_GAME_FOLLOW_STATUS_MESSAGE;
            }
        };
        AbstractC1469030oDq<OpenGameCommentMessage> abstractC1469030oDq2 = new AbstractC1469030oDq<OpenGameCommentMessage>(openPlatformContext, appId) { // from class: X.0oJc
            public final String LIZLLL;
            public InterfaceC1469430oEU LJ;
            public final MessageType LJFF;

            @Override // X.AbstractC1469030oDq
            public final MessageType LIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1469030oDq
            public final void LIZIZ(IMessage iMessage) throws JSONException {
                InterfaceC1469430oEU interfaceC1469430oEU;
                String str;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                ShelfInfo value;
                ShelfMicroAppInfo shelfMicroAppInfo;
                OpenGameCommentMessage message = (OpenGameCommentMessage) iMessage;
                Intrinsics.checkNotNullParameter(message, "message");
                JSONArray jSONArray = new JSONArray();
                for (OpenCommentInfo openCommentInfo : message.a) {
                    for (C2423709Uy c2423709Uy : openCommentInfo.a) {
                        String str2 = c2423709Uy.a;
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
                            str = shelfMicroAppInfo.a;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str2, str)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("openUID", c2423709Uy.c);
                            jSONObject.put("secNickname", openCommentInfo.b);
                            jSONObject.put("secAvatarURL", openCommentInfo.c);
                            jSONObject.put(MiPushMessage.KEY_CONTENT, openCommentInfo.d);
                            jSONObject.put("timestamp", openCommentInfo.e);
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                if (jSONArray.length() != 0 && (interfaceC1469430oEU = this.LJ) != null) {
                    String str3 = this.LIZLLL;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("commentList", jSONArray);
                    interfaceC1469430oEU.LIZ(str3, "onReceiveSpecifiedComment", jSONObject2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(openPlatformContext);
                Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                Intrinsics.checkNotNullParameter(appId, "appId");
                this.LIZLLL = appId;
                OpenPlatformAnchorServiceImpl.Companion.getClass();
                this.LJ = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZJ.get();
                this.LJFF = MessageType.OPEN_GAME_COMMENT_MESSAGE;
            }
        };
        LIZIZ("subscribeAudiencesFollowAction", new ALambdaS155S1100000_30(openPlatformContext, appId, 11));
        LIZIZ("unsubscribeAudiencesFollowAction", new ALambdaS155S1100000_30(openPlatformContext, appId, 12));
        LIZIZ("subscribeSpecifiedContentComment", new ALambdaS155S1100000_30(openPlatformContext, appId, 13));
        LIZIZ("unsubscribeAllSpecifiedContentComment", new ALambdaS155S1100000_30(openPlatformContext, appId, 14));
        LIZIZ("subscribeSpecifiedUserComment", new ALambdaS155S1100000_30(openPlatformContext, appId, 15));
        LIZIZ("unsubscribeAllSpecifiedUserComment", new ALambdaS155S1100000_30(openPlatformContext, appId, 16));
        C1469020oDp c1469020oDp = openPlatformContext.h;
        if (c1469020oDp != null) {
            c1469020oDp.LIZ(abstractC1469030oDq);
        }
        C1469020oDp c1469020oDp2 = openPlatformContext.h;
        if (c1469020oDp2 != null) {
            c1469020oDp2.LIZ(abstractC1469030oDq2);
        }
    }
}
