package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674900QSn extends RecyclerView.Adapter<C674890QSm> {
    public final Context a;
    public final C675810QWa b;
    public final MutableLiveData<String> c;
    public List<C674910QSo> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C674890QSm holder = (C674890QSm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        this.c.removeObserver(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C674890QSm.f;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d18bf, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C674890QSm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C674890QSm holder = (C674890QSm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C674910QSo data = this.d.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        String text = data.LIZ.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        holder.c = text;
        C1720340ulB c1720340ulB = data.LIZ;
        EmojiServiceProxy.get().LJI();
        HadesEmojiResManager hadesEmojiResManager = HadesEmojiResManager.LIZ;
        RemoteImageView imageView = holder.d;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        hadesEmojiResManager.LIZJ(imageView, c1720340ulB);
        holder.d.setContentDescription(c1720340ulB.getText());
        holder.e.setText(String.valueOf(data.LIZIZ));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS53S0100000_16(holder, 80));
        this.c.observe(this.b, holder);
    }

    public C674900QSn(Context context, String highLightEmojiKey, C675810QWa fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(highLightEmojiKey, "highLightEmojiKey");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = context;
        this.b = fragment;
        this.c = new MutableLiveData<>(highLightEmojiKey);
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }
}
