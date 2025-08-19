package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model.AiChatCardState;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;

/* renamed from: X.0hPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207440hPv implements C0Z1J {
    public final InterfaceC1207410hPs a;

    public C1207440hPv(C1207450hPw c1207450hPw) {
        this.a = c1207450hPw;
    }

    @Override // X.C0Z1J
    public final void LLJIJIL(FeedStructModel feedStructModel) {
        InterfaceC1207410hPs interfaceC1207410hPs = this.a;
        if (interfaceC1207410hPs != null) {
            C1207430hPu c1207430hPuLIZIZ = LIZIZ(feedStructModel);
            if (c1207430hPuLIZIZ != null) {
                c1207430hPuLIZIZ.LIZ(AiChatCardState.DETACH);
            } else {
                c1207430hPuLIZIZ = null;
            }
            interfaceC1207410hPs.LIZ(c1207430hPuLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardDetach ");
        sb.append(LIZ(feedStructModel));
        C1200500hEj.LIZJ("CardModelProviderProxy", StringBuilderCache.release(sb));
    }

    @Override // X.C0Z1J
    public final void LLJLLIL(FeedStructModel feedStructModel) {
        InterfaceC1207410hPs interfaceC1207410hPs = this.a;
        if (interfaceC1207410hPs != null) {
            C1207430hPu c1207430hPuLIZIZ = LIZIZ(feedStructModel);
            if (c1207430hPuLIZIZ != null) {
                c1207430hPuLIZIZ.LIZ(AiChatCardState.RENDERED);
            } else {
                c1207430hPuLIZIZ = null;
            }
            interfaceC1207410hPs.LIZ(c1207430hPuLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardRendered ");
        sb.append(LIZ(feedStructModel));
        C1200500hEj.LIZJ("CardModelProviderProxy", StringBuilderCache.release(sb));
    }

    @Override // X.C0Z1J
    public final void LLLLZI(FeedStructModel feedStructModel) {
        InterfaceC1207410hPs interfaceC1207410hPs = this.a;
        if (interfaceC1207410hPs != null) {
            C1207430hPu c1207430hPuLIZIZ = LIZIZ(feedStructModel);
            if (c1207430hPuLIZIZ != null) {
                c1207430hPuLIZIZ.LIZ(AiChatCardState.RENDER_ERROR);
            } else {
                c1207430hPuLIZIZ = null;
            }
            interfaceC1207410hPs.LIZ(c1207430hPuLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardRenderError ");
        sb.append(LIZ(feedStructModel));
        C1200500hEj.LIZJ("CardModelProviderProxy", StringBuilderCache.release(sb));
    }

    @Override // X.C0Z1J
    public final void v(FeedStructModel feedStructModel) {
        InterfaceC1207410hPs interfaceC1207410hPs = this.a;
        if (interfaceC1207410hPs != null) {
            C1207430hPu c1207430hPuLIZIZ = LIZIZ(feedStructModel);
            if (c1207430hPuLIZIZ != null) {
                c1207430hPuLIZIZ.LIZ(AiChatCardState.ATTACH);
            } else {
                c1207430hPuLIZIZ = null;
            }
            interfaceC1207410hPs.LIZ(c1207430hPuLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardAttach ");
        sb.append(LIZ(feedStructModel));
        C1200500hEj.LIZJ("CardModelProviderProxy", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1207430hPu LIZIZ(com.ss.ugc.android.cachalot.core.model.FeedStructModel r5) {
        /*
            r4 = this;
            X.0hPs r1 = r4.a
            r3 = 0
            if (r1 == 0) goto L48
            if (r5 == 0) goto L46
            java.lang.String r0 = r5.getId()
        Lb:
            X.0hPu r0 = r1.LIZIZ(r0)
            if (r0 == 0) goto L48
            r3 = r0
        L12:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.LIZJ
            if (r2 == 0) goto L45
            java.lang.String r1 = "schema"
            if (r5 == 0) goto L40
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r5.getFeedModel()
            if (r0 == 0) goto L40
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.getRenderInfo()
            if (r0 == 0) goto L40
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = (com.ss.ugc.android.cachalot.core.model.RenderInfoItem) r0
            if (r0 == 0) goto L40
            com.google.gson.JsonObject r0 = r0.LIZ()
            if (r0 == 0) goto L40
            com.google.gson.JsonElement r0 = r0.get(r1)
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getAsString()
            if (r0 != 0) goto L42
        L40:
            java.lang.String r0 = ""
        L42:
            r2.put(r1, r0)
        L45:
            return r3
        L46:
            r0 = r3
            goto Lb
        L48:
            X.0hPs r0 = r4.a
            if (r0 == 0) goto L45
            X.0hPu r3 = r0.LJ(r5)
            if (r3 == 0) goto L45
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207440hPv.LIZIZ(com.ss.ugc.android.cachalot.core.model.FeedStructModel):X.0hPu");
    }

    public static String LIZ(FeedStructModel feedStructModel) {
        String id;
        String id2;
        String strLIZJ;
        Integer numValueOf;
        RenderInfoItem renderInfoItem;
        RenderInfoItem renderInfoItem2;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        RenderInfoItem renderInfoItem3;
        FeedStructModel feedStructModelM1036getParent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardId=");
        String cardTypeName = null;
        if (feedStructModel != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(", parentCardId=");
        if (feedStructModel != null && (feedStructModelM1036getParent = feedStructModel.m1036getParent()) != null) {
            id2 = feedStructModelM1036getParent.getId();
        } else {
            id2 = null;
        }
        sb.append(id2);
        sb.append(", renderType=");
        if (feedStructModel != null && (renderInfoItem3 = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem3.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(", cardType=");
        if (feedStructModel != null && (renderInfoItem2 = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem2.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null) {
            numValueOf = Integer.valueOf(jsonElement.getAsInt());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", cardTypeName=");
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        }
        sb.append(cardTypeName);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0Z1J
    public final void LLF(FeedStructModel feedStructModel, View view, Integer num) {
        InterfaceC1207410hPs interfaceC1207410hPs = this.a;
        if (interfaceC1207410hPs != null) {
            C1207430hPu c1207430hPuLIZIZ = LIZIZ(feedStructModel);
            if (c1207430hPuLIZIZ != null) {
                c1207430hPuLIZIZ.LIZ(AiChatCardState.BIND);
            } else {
                c1207430hPuLIZIZ = null;
            }
            interfaceC1207410hPs.LIZ(c1207430hPuLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardBind ");
        sb.append(LIZ(feedStructModel));
        C1200500hEj.LIZJ("CardModelProviderProxy", StringBuilderCache.release(sb));
    }
}
