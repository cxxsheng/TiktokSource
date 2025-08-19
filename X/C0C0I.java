package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDummyEmoji;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0I, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C0I extends RecyclerView.Adapter<C0C0J> {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public List<TalkRoomBaseDynamicEmoji> e = new ArrayList();
    public InterfaceC2168008Up f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        InterfaceC2168008Up interfaceC2168008Up;
        C0C0J holder = (C0C0J) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = holder.f;
        if (talkRoomBaseDynamicEmoji != null && (interfaceC2168008Up = this.f) != null) {
            interfaceC2168008Up.onEmojiShow(talkRoomBaseDynamicEmoji);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLIL(List<? extends TalkRoomBaseDynamicEmoji> emojiList) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        int i3 = 0;
        if (Lists.isEmpty(emojiList)) {
            i2 = 0;
        } else {
            int size = emojiList.size() / this.d;
            if (emojiList.size() % this.d > 0) {
                i = 1;
            } else {
                i = 0;
            }
            i2 = size + i;
        }
        int i4 = i2 * this.d;
        TalkRoomBaseDynamicEmoji[] talkRoomBaseDynamicEmojiArr = new TalkRoomBaseDynamicEmoji[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            talkRoomBaseDynamicEmojiArr[i5] = new TalkRoomDummyEmoji();
        }
        for (Object obj : emojiList) {
            int i6 = i3 + 1;
            int i7 = this.a;
            int i8 = this.b;
            int i9 = this.d;
            int i10 = i3 / i9;
            int i11 = i3 % i9;
            int i12 = i11 / i8;
            int i13 = (i7 * (i11 - (i8 * i12))) + i12 + (i10 * i9);
            if (i13 < i4) {
                talkRoomBaseDynamicEmojiArr[i13] = obj;
            }
            i3 = i6;
        }
        List<TalkRoomBaseDynamicEmoji> mutableList = ArraysKt___ArraysKt.toMutableList(talkRoomBaseDynamicEmojiArr);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C271250AdM(this.e, mutableList));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.e = mutableList;
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3ca0, parent, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = this.c / this.b;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0C0J(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C0C0J holder = (C0C0J) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = this.e.get(i);
        if (talkRoomBaseDynamicEmoji != null) {
            if (talkRoomBaseDynamicEmoji instanceof TalkRoomDummyEmoji) {
                holder.itemView.setVisibility(4);
                return;
            }
            if (talkRoomBaseDynamicEmoji.type != TalkRoomBaseDynamicEmoji.Type.NormalEmoji) {
                return;
            }
            holder.itemView.setVisibility(0);
            holder.f = talkRoomBaseDynamicEmoji;
            ImageUtil.LJ(holder.a, talkRoomBaseDynamicEmoji.emojiImage(), R.drawable.__res_0x7f086c69);
            C0AOC c0aocEmojiPermission = talkRoomBaseDynamicEmoji.emojiPermission();
            if (c0aocEmojiPermission != null && !c0aocEmojiPermission.hasPermission) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                holder.b.setVisibility(0);
                holder.a.setAlpha(0.6f);
            } else {
                holder.b.setVisibility(8);
                holder.a.setAlpha(1.0f);
            }
            AbstractC264980AJx abstractC264980AJxEmojiTag = talkRoomBaseDynamicEmoji.emojiTag();
            if (abstractC264980AJxEmojiTag != null && !TextUtils.isEmpty(abstractC264980AJxEmojiTag.LIZ)) {
                holder.c.setVisibility(0);
                holder.c.setText(abstractC264980AJxEmojiTag.LIZ);
            } else {
                holder.c.setVisibility(8);
            }
            holder.d.setVisibility(8);
            String str = null;
            if (talkRoomBaseDynamicEmoji.isNewRandomEmoji()) {
                holder.a.setAlpha(1.0f);
                String emojiLabelOrNull = talkRoomBaseDynamicEmoji.getEmojiLabelOrNull();
                if (emojiLabelOrNull != null && (true ^ TextUtils.isEmpty(emojiLabelOrNull))) {
                    holder.d.setText(emojiLabelOrNull);
                    holder.d.setAlpha(1.0f);
                    holder.d.setVisibility(0);
                }
                if (talkRoomBaseDynamicEmoji.disable) {
                    holder.a.setAlpha(0.3f);
                    holder.d.setAlpha(0.3f);
                }
            }
            C0AOC c0aocEmojiPermission2 = talkRoomBaseDynamicEmoji.emojiPermission();
            if (c0aocEmojiPermission2 != null) {
                str = c0aocEmojiPermission2.bottomText;
            }
            if (TextUtils.isEmpty(str)) {
                holder.e.setVisibility(8);
            } else {
                holder.e.setVisibility(0);
                holder.e.setText(str);
            }
            LiveAccessibilityHelper.LIZ(holder.itemView, talkRoomBaseDynamicEmoji.emojiName);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, C05F3.LIZ(500L, new ALambdaS479S0200000_6(this, talkRoomBaseDynamicEmoji, 41)));
        }
    }

    public C0C0I(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i * i2;
    }
}
