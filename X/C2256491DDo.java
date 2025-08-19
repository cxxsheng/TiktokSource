package X;

import android.app.Activity;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.SelfEmoji;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256491DDo extends AbstractC1409950mgY<C18MJ, Object> {
    public final Activity a;

    public C2256491DDo(Activity activity) {
        this.a = activity;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
        String asString;
        int i;
        int i2;
        String asString2;
        String asString3;
        String asString4;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        String asString5;
        JsonElement jsonElement6;
        String asString6;
        JsonElement jsonElement7;
        String asString7;
        JsonElement jsonElement8;
        C18MJ params = (C18MJ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        SelfEmoji selfEmoji = new SelfEmoji();
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        JsonArray asJsonArray = null;
        if (jsonObjectLIZIZ != null && (jsonElement8 = jsonObjectLIZIZ.get("id")) != null) {
            asString = jsonElement8.getAsString();
        } else {
            asString = null;
        }
        selfEmoji.setId(asString);
        boolean z = false;
        if (jsonObjectLIZIZ != null && (jsonElement7 = jsonObjectLIZIZ.get("width")) != null && (asString7 = jsonElement7.getAsString()) != null) {
            i = Integer.parseInt(asString7);
        } else {
            i = 0;
        }
        selfEmoji.setViewWidth(i);
        if (jsonObjectLIZIZ != null && (jsonElement6 = jsonObjectLIZIZ.get("height")) != null && (asString6 = jsonElement6.getAsString()) != null) {
            i2 = Integer.parseInt(asString6);
        } else {
            i2 = 0;
        }
        selfEmoji.setViewHeight(i2);
        if (jsonObjectLIZIZ != null && (jsonElement5 = jsonObjectLIZIZ.get("is_gif")) != null && (asString5 = jsonElement5.getAsString()) != null) {
            z = Boolean.parseBoolean(asString5);
        }
        selfEmoji.setGif(z);
        if (jsonObjectLIZIZ != null && (jsonElement4 = jsonObjectLIZIZ.get("web_uri")) != null) {
            asString2 = jsonElement4.getAsString();
        } else {
            asString2 = null;
        }
        selfEmoji.setWebUri(asString2);
        if (jsonObjectLIZIZ != null && (jsonElement3 = jsonObjectLIZIZ.get("animate_type")) != null) {
            asString3 = jsonElement3.getAsString();
        } else {
            asString3 = null;
        }
        selfEmoji.setAnimateType(asString3);
        if (jsonObjectLIZIZ != null && (jsonElement2 = jsonObjectLIZIZ.get("display_name")) != null) {
            asString4 = jsonElement2.getAsString();
        } else {
            asString4 = null;
        }
        selfEmoji.setDisplayName(asString4);
        if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("url_list")) != null) {
            asJsonArray = jsonElement.getAsJsonArray();
        }
        ArrayList arrayList = new ArrayList();
        if (asJsonArray != null) {
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                String asString8 = it.next().getAsString();
                Intrinsics.checkNotNullExpressionValue(asString8, "getAsString(...)");
                arrayList.add(asString8);
            }
        }
        selfEmoji.setUrls(arrayList);
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(arrayList);
        imageModel.width = selfEmoji.getViewWidth();
        imageModel.height = selfEmoji.getViewHeight();
        imageModel.setUri(selfEmoji.getWebUri());
        selfEmoji.setAnimatedImage(imageModel);
        selfEmoji.setStaticImage(selfEmoji.getAnimatedImage());
        if (Intrinsics.areEqual(params.LIZ(), "add")) {
            ((IHostEmoji) ServiceManager.LJIIJ(IHostEmoji.class)).addSelfEmoji(this.a, selfEmoji);
        } else {
            ((IHostEmoji) ServiceManager.LJIIJ(IHostEmoji.class)).previewSelfEmoji(this.a, selfEmoji);
        }
    }
}
