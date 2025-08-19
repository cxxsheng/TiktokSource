package X;

import Y.ACListenerS41S0200000_29;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.panel.EmojiViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377560lqJ extends RecyclerView.Adapter<C1377520lqF> {
    public final Fragment a;
    public final List<C1377570lqK> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1377520lqF holder = (C1377520lqF) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.unbind();
    }

    public C1377560lqJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String str = ((C1377570lqK) ((ArrayList) this.b).get(i)).LIZLLL;
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//im/send_light_interaction", false, 2, (Object) null)) {
            return 0;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getXrtcAwemeService().LJJJJ(str)) {
            return 2;
        }
        if (!platformAbility.getCamera().LIZIZ(str)) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        C1377520lqF emojiViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c73, parent, false);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    emojiViewHolder = new C1377520lqF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                } else {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    emojiViewHolder = new C1377520lqF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lqC
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }

                        @Override // X.C1377520lqF
                        public final void h2(C1377570lqK data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            Fragment fragment = this.a;
                            Intrinsics.checkNotNull(fragment);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS41S0200000_29(C1377450lq8.LIZ(fragment), data, 17));
                        }
                    };
                }
            } else {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                emojiViewHolder = new C1377520lqF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lqD
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }

                    @Override // X.C1377520lqF
                    public final void h2(C1377570lqK data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Fragment fragment = this.a;
                        Intrinsics.checkNotNull(fragment);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS41S0200000_29(C1377450lq8.LIZ(fragment), data, 18));
                    }
                };
            }
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            emojiViewHolder = new EmojiViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Fragment fragment = this.a;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        emojiViewHolder.a = fragment;
        return emojiViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String string;
        C1377520lqF holder = (C1377520lqF) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1377570lqK data = (C1377570lqK) ((ArrayList) this.b).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        RemoteImageView imageView = holder.b;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (C1865790yXm.LJIILJJIL() && IMExtensionsKt.isNonNullOrEmpty(data.LIZIZ)) {
            String str = data.LIZIZ;
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setCallerId("interactive_vh");
            imageView.setVisibility(0);
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        } else {
            String str2 = data.LIZ;
            FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(imageView);
            frescoLoadParams2.LIZLLL = str2;
            frescoLoadParams2.setCallerId("interactive_vh");
            imageView.setVisibility(0);
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams2);
        }
        holder.c.setText(data.LIZJ);
        C1511405p7.LIZIZ(holder.itemView);
        holder.h2(data);
        StringBuilder sb = StringBuilderCache.get();
        String str3 = data.LIZJ;
        if (Intrinsics.areEqual(str3, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a8e))) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b51);
        } else if (Intrinsics.areEqual(str3, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b2f))) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cae);
        } else {
            string = data.LIZJ;
        }
        sb.append(string);
        sb.append(", ");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(holder.itemView, StringBuilderCache.release(sb));
    }
}
