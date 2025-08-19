package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0r8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581030r8U extends RecyclerView.ViewHolder {
    public final AbstractC1582200rAN a;
    public final long b;
    public final TextView c;
    public final LinearLayout d;
    public final RecyclerView e;
    public final C849740XEz f;
    public final LinearLayoutManager g;
    public final Boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581030r8U(View itemView, AbstractC1582200rAN abstractC1582200rAN, long j) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = abstractC1582200rAN;
        this.b = j;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1pp_res_0x7f0ab43a);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jpp);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jpr);
        this.f = new C849740XEz();
        this.g = new LinearLayoutManager(itemView.getContext(), 0, false);
        this.h = new SettingKey<Boolean>() { // from class: X.081o
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public final void h2(Context context, C1581080r8Z c1581080r8Z, String str, AbstractC1582200rAN abstractC1582200rAN) {
        InteractivityPlatformContext interactivityPlatformContext;
        InterfaceC1162704Zy<C1582990rBe> interfaceC1162704ZyZk1;
        String str2;
        Long longOrNull;
        CommentFlowContext commentFlowContextLJJIL;
        InteractivityPlatformContext interactivityPlatformContext2;
        InterfaceC1162704Zy<C1582990rBe> interfaceC1162704ZyZk12;
        String str3;
        Integer intOrNull;
        int i = c1581080r8Z.LIZ;
        int iIntValue = 0;
        if (i != 1) {
            if (i == 2) {
                String strLIZ = c1581080r8Z.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getEntranceType(...)");
                C1576990r1y.LIZLLL(c1581080r8Z, strLIZ, c1581080r8Z.LJFF, str, this.b, c1581080r8Z.LJI);
                Map<String, String> map = c1581080r8Z.LIZLLL;
                if (map != null && (str2 = map.get("emoji_id")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    long jLongValue = longOrNull.longValue();
                    Map<String, String> map2 = c1581080r8Z.LIZLLL;
                    if (map2 != null && (str3 = map2.get("emoji_scale")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    HashMap map3 = new HashMap();
                    map3.put("is_word_to_vipemoji", ProfileManager.VERSION);
                    map3.put("message_source", "association");
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    ISendCommentEvent.Sender sender = ISendCommentEvent.Sender.SubscribeJSB;
                    HashMap map4 = new HashMap();
                    if (abstractC1582200rAN != null) {
                        commentFlowContextLJJIL = abstractC1582200rAN.LJJIL();
                    } else {
                        commentFlowContextLJJIL = null;
                    }
                    rxBusLIZJ.LIZ(new SendSubscribeEmojiEvent(jLongValue, 3, iIntValue, false, sender, map4, commentFlowContextLJJIL, map3));
                    if (abstractC1582200rAN != null) {
                        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
                        if ((interfaceC1583400rCJLJ instanceof InteractivityPlatformContext) && (interactivityPlatformContext2 = (InteractivityPlatformContext) interfaceC1583400rCJLJ) != null && (interfaceC1162704ZyZk12 = interactivityPlatformContext2.Zk1()) != null) {
                            interfaceC1162704ZyZk12.setValue(null);
                        }
                        if (this.h.booleanValue()) {
                            abstractC1582200rAN.LJJIII();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        String strLIZ2 = c1581080r8Z.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ2, "getEntranceType(...)");
        C1576990r1y.LIZLLL(c1581080r8Z, strLIZ2, c1581080r8Z.LJFF, str, this.b, c1581080r8Z.LJI);
        String str4 = c1581080r8Z.LIZJ;
        if (str4 != null && str4.length() != 0) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c1581080r8Z.LIZJ);
        }
        if (abstractC1582200rAN == null) {
            return;
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLJ2 = C1578090r3k.LJ();
        if ((interfaceC1583400rCJLJ2 instanceof InteractivityPlatformContext) && (interactivityPlatformContext = (InteractivityPlatformContext) interfaceC1583400rCJLJ2) != null && (interfaceC1162704ZyZk1 = interactivityPlatformContext.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(null);
        }
        if (!this.h.booleanValue()) {
            return;
        }
        abstractC1582200rAN.LJJIII();
    }
}
