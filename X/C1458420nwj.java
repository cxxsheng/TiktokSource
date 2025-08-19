package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458420nwj extends RecyclerView.Adapter<C1458450nwm> {
    public final Context a;
    public final boolean b;
    public ArrayList<C1458430nwk> c;
    public int d;
    public boolean e;
    public InterfaceC289780BHh f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C1458420nwj(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = z;
        this.c = new ArrayList<>();
        this.d = 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3c86, p0, false);
        if (this.b) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(C1621630sBy.LIZJ(8.0f), 0, C1621630sBy.LIZJ(8.0f), 0);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1458450nwm c1458450nwm = new C1458450nwm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        TextView textView = c1458450nwm.c;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(this, c1458450nwm, 158));
        }
        return c1458450nwm;
    }

    public final void LLLLIL(int i, C1458450nwm c1458450nwm) {
        C1458430nwk c1458430nwk = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(c1458430nwk, "get(...)");
        C1458430nwk c1458430nwk2 = c1458430nwk;
        HSImageView hSImageView = c1458450nwm.a;
        String str = c1458430nwk2.LIZIZ;
        ImageUtil.loadImageWithRadius(hSImageView, new ImageModel(str, CollectionsKt__CollectionsJVMKt.listOf(str)), R.color.transparent, 4);
        TextView textView = c1458450nwm.b;
        if (textView != null) {
            textView.setText(c1458430nwk2.LIZJ);
        }
        if (this.b) {
            ImageView imageView = c1458450nwm.f;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView2 = c1458450nwm.b;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
            }
            TextView textView3 = c1458450nwm.c;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
            }
            FloatWindowSetting.LJIIIIZZ(c1458450nwm.b);
        }
        if (c1458430nwk2.LJIIJ) {
            FrameLayout frameLayout = c1458450nwm.d;
            if (frameLayout != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, false);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = c1458450nwm.d;
        if (frameLayout2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(frameLayout2, true);
        }
        TextView textView4 = c1458450nwm.c;
        if (textView4 != null) {
            textView4.setTextColor(C1621630sBy.LJ(R.color.white));
        }
        String str2 = c1458430nwk2.LIZLLL;
        int iHashCode = str2.hashCode();
        if (iHashCode != 49) {
            if (iHashCode != 51) {
                if (iHashCode == 53 && str2.equals("5")) {
                    TextView textView5 = c1458450nwm.c;
                    if (textView5 != null) {
                        textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119814));
                    }
                    FrameLayout frameLayout3 = c1458450nwm.d;
                    if (frameLayout3 != null) {
                        frameLayout3.setBackgroundColor(0);
                    }
                    c1458450nwm.itemView.setAlpha(0.5f);
                    return;
                }
                return;
            }
            if (!str2.equals("3")) {
                return;
            }
            if (this.b) {
                if (c1458430nwk2.LJIIJJI) {
                    FrameLayout frameLayout4 = c1458450nwm.d;
                    if (frameLayout4 != null) {
                        frameLayout4.setForeground(null);
                    }
                } else {
                    FrameLayout frameLayout5 = c1458450nwm.d;
                    if (frameLayout5 != null) {
                        frameLayout5.setForeground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086201));
                    }
                }
            }
            FrameLayout frameLayout6 = c1458450nwm.d;
            if (frameLayout6 != null) {
                frameLayout6.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867c1));
            }
            TextView textView6 = c1458450nwm.c;
            if (textView6 != null) {
                textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119817));
            }
            c1458450nwm.itemView.setAlpha(1.0f);
            return;
        }
        if (!str2.equals(ProfileManager.VERSION)) {
            return;
        }
        TextView textView7 = c1458450nwm.c;
        if (textView7 != null) {
            textView7.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11afd6));
        }
        if (this.b) {
            if (c1458430nwk2.LJIIJJI) {
                FrameLayout frameLayout7 = c1458450nwm.d;
                if (frameLayout7 != null) {
                    frameLayout7.setForeground(null);
                }
            } else {
                FrameLayout frameLayout8 = c1458450nwm.d;
                if (frameLayout8 != null) {
                    frameLayout8.setForeground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086201));
                }
            }
            FrameLayout frameLayout9 = c1458450nwm.d;
            if (frameLayout9 != null) {
                frameLayout9.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f6));
            }
        } else {
            FrameLayout frameLayout10 = c1458450nwm.d;
            if (frameLayout10 != null) {
                frameLayout10.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867c2));
            }
        }
        c1458450nwm.itemView.setAlpha(1.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float f;
        C1458450nwm holder = (C1458450nwm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ProgressBar progressBar = holder.e;
        if (progressBar != null) {
            UtilityKotlinExtentionsKt.LJIJI(progressBar);
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float f2 = 16.0f;
        if (i == 0) {
            if (this.b) {
                f = 0.0f;
            } else if (this.e) {
                f = 12.0f;
            } else {
                f = 16.0f;
            }
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(f);
        } else {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(6.5f);
        }
        if (i == this.c.size() - 1) {
            if (this.b) {
                f2 = 8.0f;
            }
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(f2);
        } else {
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(6.5f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
        int i2 = this.d;
        if (i2 == 1) {
            LLLLIL(i, holder);
            return;
        }
        if (i2 == 2) {
            LLLLIL(i, holder);
            return;
        }
        if (i2 == 4) {
            LLLLIL(i, holder);
            return;
        }
        if (i2 != 3) {
            return;
        }
        C1458430nwk c1458430nwk = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(c1458430nwk, "get(...)");
        C1458430nwk c1458430nwk2 = c1458430nwk;
        HSImageView hSImageView = holder.a;
        String str = c1458430nwk2.LIZIZ;
        ImageUtil.loadImageWithRadius(hSImageView, new ImageModel(str, CollectionsKt__CollectionsJVMKt.listOf(str)), R.color.transparent, 4);
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(c1458430nwk2.LIZJ);
        }
        if (this.b) {
            ImageView imageView = holder.f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TextView textView2 = holder.b;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
            }
            TextView textView3 = holder.c;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
            }
            FloatWindowSetting.LJIIIIZZ(holder.b);
        }
        if (Intrinsics.areEqual(c1458430nwk2.LJIIIZ, Boolean.TRUE)) {
            FrameLayout frameLayout = holder.d;
            if (frameLayout != null) {
                frameLayout.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867c1));
            }
            holder.itemView.setAlpha(1.0f);
            TextView textView4 = holder.c;
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11980a));
            }
            TextView textView5 = holder.c;
            if (textView5 == null) {
                return;
            }
            textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f61));
            return;
        }
        if (this.b) {
            FrameLayout frameLayout2 = holder.d;
            if (frameLayout2 != null) {
                frameLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f6));
            }
        } else {
            FrameLayout frameLayout3 = holder.d;
            if (frameLayout3 != null) {
                frameLayout3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0867c2));
            }
        }
        holder.itemView.setAlpha(1.0f);
        TextView textView6 = holder.c;
        if (textView6 != null) {
            textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119809));
        }
        TextView textView7 = holder.c;
        if (textView7 == null) {
            return;
        }
        textView7.setTextColor(C1621630sBy.LJ(R.color.white));
    }
}
