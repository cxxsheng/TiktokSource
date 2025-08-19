package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgViewHolder;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0Ljc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555410Ljc extends RecyclerView.Adapter<SpecificMsgViewHolder> {
    public final C395790FXa a;
    public List<Message> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C555410Ljc(C395790FXa config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a53, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SpecificMsgViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        StoryVideoContent storyVideoContent;
        String duration;
        Double doubleOrNull;
        String str;
        SpecificMsgViewHolder holder = (SpecificMsgViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Message message = (Message) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        holder.d = message;
        if (message != null) {
            C0MGT.LIZIZ(message, "medium", new ALambdaS844S0100000_13(holder, 564), new ALambdaS897S0100000_13(holder, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._4gb_res_0x7f0ac5aa);
            if (message.getMsgType() == 30 && (storyVideoContent = (StoryVideoContent) CommonExtKt.LJJJZ(message, StoryVideoContent.class, true)) != null && (duration = storyVideoContent.getDuration()) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(duration)) != null && doubleOrNull.doubleValue() >= 0.0d && !CommonExtKt.LJJIIZI(message)) {
                textView.setVisibility(0);
                textView.setShadowLayer(UExKt.dp(5), 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
                int iDoubleValue = (int) (doubleOrNull.doubleValue() / 3600);
                double d = iDoubleValue * 3600;
                int iDoubleValue2 = (int) ((doubleOrNull.doubleValue() - d) / 60);
                int iDoubleValue3 = (int) ((doubleOrNull.doubleValue() - d) - (iDoubleValue2 * 60));
                if (iDoubleValue > 0) {
                    str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iDoubleValue), Integer.valueOf(iDoubleValue2), Integer.valueOf(iDoubleValue3)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iDoubleValue2), Integer.valueOf(iDoubleValue3)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                textView.setText("");
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.o9y);
            if (CommonExtKt.LJJIIZI(message)) {
                C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            View view = holder.itemView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("图片,");
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
        }
    }
}
