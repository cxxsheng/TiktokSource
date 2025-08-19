package Y;

import X.C1849320y7D;
import X.C1866710yZG;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentCellLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S2300000_36;

/* loaded from: classes6.dex */
public class ACallableS2S2200000_13 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS2S2200000_13 aCallableS2S2200000_13) {
        if (!Fresco.hasBeenInitialized()) {
            IMLog.LIZJ("Fresco is not initialized!");
        } else {
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(aCallableS2S2200000_13.s0));
            final String str = aCallableS2S2200000_13.s1;
            final Resources resources = (Resources) aCallableS2S2200000_13.l2;
            final String str2 = aCallableS2S2200000_13.s0;
            final Function1 function1 = (Function1) aCallableS2S2200000_13.l3;
            ConsumerC consumerC = new ConsumerC() { // from class: X.0MCS
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    MapModeKtxKt.runOnUiThread(UIManager.LIZ, 0L, new ALambdaS26S2300000_36((Bitmap) obj, (Bitmap) str, (String) resources, (Resources) str2, (String) function1, (Function1<? super Drawable, Unit>) 5));
                }
            };
            imFrescoUtils.getClass();
            ImFrescoUtils.LIZLLL(0, 0, consumerC, urlModel, "UIManage1");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS2S2200000_13 aCallableS2S2200000_13) {
        String strLJJJI;
        String strLJJJJ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", ((GroupCreateContentCellLogic) aCallableS2S2200000_13.l2).getSessionInfo().getConversationId());
        c1849320y7D.LJJIFFI("event", aCallableS2S2200000_13.s0);
        Conversation conversation = (Conversation) aCallableS2S2200000_13.l3;
        String strLJJLIIIJLLLLLLLZ = null;
        if (conversation != null) {
            strLJJJI = ConversationExtKt.LJJJI(conversation);
        } else {
            strLJJJI = null;
        }
        c1849320y7D.LJJIFFI("group_category", strLJJJI);
        Conversation conversation2 = (Conversation) aCallableS2S2200000_13.l3;
        if (conversation2 != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversation2);
        } else {
            strLJJJJ = null;
        }
        c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
        Conversation conversation3 = (Conversation) aCallableS2S2200000_13.l3;
        if (conversation3 != null) {
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation3);
        }
        c1849320y7D.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        String str = aCallableS2S2200000_13.s1;
        if (str != null) {
            c1849320y7D.LJJIFFI("location", str);
        }
        C1866710yZG.LJFF("group_setting_card", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public ACallableS2S2200000_13(Object obj, String str, String str2, Object obj2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = obj;
        this.l3 = obj2;
    }
}
