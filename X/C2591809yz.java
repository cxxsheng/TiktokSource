package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.DisplayItem;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.live.base.model.message.TextItem;
import com.bytedance.android.livesdk.message.model.NotifyEffectMessage;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2591809yz implements C07VH, InterfaceC261430A6g {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC261430A6g
    public final void LIZ(InterfaceC1628180sMX messageManager, long j, long j2, String giftName, long j3, String prefix, String suffix) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(giftName, "giftName");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        NotifyEffectMessage notifyEffectMessage = new NotifyEffectMessage();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = j2;
        commonMessageData.setShowMsg(true);
        notifyEffectMessage.baseMessage = commonMessageData;
        NotifyEffectMessage.Background background = new NotifyEffectMessage.Background();
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/interaction_im_interact_gift.png", "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/interaction_im_interact_gift.png", "https://lf5-webcastcdn-tos.douyinstatic.com/obj/live-android/interaction_im_interact_gift.png"}));
        imageModel.setUri("webcast/interaction_im_interact_gift.png");
        background.b = imageModel;
        notifyEffectMessage.e = background;
        C09WT c09wt = new C09WT();
        c09wt.b = 3000;
        c09wt.c = 3001;
        notifyEffectMessage.f = c09wt;
        CombinedText combinedText = new CombinedText();
        ArrayList arrayList = new ArrayList();
        DisplayItem displayItem = new DisplayItem();
        displayItem.setDisplayItemType(2);
        TextItem textItem = new TextItem();
        IText text = new Text();
        text.setKey("interact_gift_notify");
        text.setDefaultPattern("{0:string}{1:string}");
        ArrayList arrayList2 = new ArrayList();
        TextPiece textPiece = new TextPiece();
        textPiece.setType(1);
        TextFormat textFormat = new TextFormat();
        textFormat.setColor("#C8FFFFFF");
        textFormat.setWeight(400);
        textFormat.setUseRemoteColor(true);
        textPiece.setFormat(textFormat);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix);
        sb.append(giftName);
        sb.append(suffix);
        textPiece.setStringValue(StringBuilderCache.release(sb));
        arrayList2.add(textPiece);
        TextPiece textPiece2 = new TextPiece();
        textPiece2.setType(1);
        TextFormat textFormat2 = new TextFormat();
        textFormat2.setColor("#FACE15");
        textFormat2.setWeight(400);
        textFormat2.setUseRemoteColor(true);
        textPiece2.setFormat(textFormat2);
        textPiece2.setStringValue("点击设置 >  ");
        arrayList2.add(textPiece2);
        text.setPieces(arrayList2);
        textItem.setText(text);
        displayItem.setTextItem(textItem);
        arrayList.add(displayItem);
        combinedText.setDisplayItems(arrayList);
        SchemaInfo schemaInfo = new SchemaInfo();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webcast_inroom_ugc_gift_panel?gift_id=");
        sb2.append(j3);
        sb2.append("&source_from=2&click_from=message");
        schemaInfo.setSchemaUrl(StringBuilderCache.release(sb2));
        combinedText.setSchemaInfo(schemaInfo);
        notifyEffectMessage.i = combinedText;
        NotifyEffectMessage.SceneConfig sceneConfig = new NotifyEffectMessage.SceneConfig();
        sceneConfig.b = "livehead_enter_prompt_interact_gift";
        sceneConfig.c = 100000L;
        notifyEffectMessage.g = sceneConfig;
        messageManager.insertMessage(notifyEffectMessage, false);
    }
}
