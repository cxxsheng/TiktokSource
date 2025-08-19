package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS7S0300000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289790BHi extends RecyclerView.Adapter<C289800BHj> {
    public final List<C289810BHk> a;
    public final AnnounceChooseViewModel b;
    public final OpenAnnounceChooseConfig c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C289800BHj holder = (C289800BHj) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder(holder, i, new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d37bd, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C289800BHj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
    }

    public C289790BHi(List<C289810BHk> dataList, AnnounceChooseViewModel vm, OpenAnnounceChooseConfig openAnnounceChooseConfig) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = dataList;
        this.b = vm;
        this.c = openAnnounceChooseConfig;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C289800BHj holder, int i, List<Object> payloads) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        String str3;
        TextView textView;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            C289810BHk curRenderItem = this.a.get(i);
            List<C289810BHk> dataList = this.a;
            holder.getClass();
            Intrinsics.checkNotNullParameter(curRenderItem, "curRenderItem");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            C289830BHm c289830BHm = curRenderItem.LJ;
            TextView textView2 = holder.p;
            if (textView2 != null) {
                textView2.setVisibility(c289830BHm.LIZ);
            }
            TextView textView3 = holder.q;
            if (textView3 != null) {
                textView3.setVisibility(c289830BHm.LIZIZ);
            }
            TextView textView4 = holder.f;
            if (textView4 != null) {
                textView4.setText(curRenderItem.LIZIZ.LIZ);
            }
            C289820BHl c289820BHl = curRenderItem.LIZIZ;
            String str4 = c289820BHl.LIZIZ;
            String str5 = c289820BHl.LIZJ;
            TextView textView5 = holder.g;
            if (textView5 != null) {
                textView5.setText(str4);
            }
            TextView textView6 = holder.h;
            if (textView6 != null) {
                textView6.setText(str5);
            }
            if (str4 != null && str4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            boolean z4 = !z;
            if (str5 != null && str5.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z5 = !z2;
            if (curRenderItem.LJI != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            TextView textView7 = holder.g;
            TextView textView8 = holder.h;
            View view = holder.s;
            View view2 = holder.f1390t;
            View view3 = holder.u;
            if (textView7 != null) {
                if (z4) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                textView7.setVisibility(i6);
            }
            if (textView8 != null) {
                if (z5) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                textView8.setVisibility(i5);
            }
            if (view != null) {
                if (z3) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                view.setVisibility(i4);
            }
            if (view2 != null) {
                if (z4 && z5) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                view2.setVisibility(i3);
            }
            if (view3 != null) {
                if (z5 && z3) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view3.setVisibility(i2);
            }
            if (z4 && z5 && z3) {
                TextView textView9 = holder.g;
                if (textView9 != null) {
                    textView9.setMaxWidth(C1621630sBy.LIZJ(100.0f));
                }
                TextView textView10 = holder.h;
                if (textView10 != null) {
                    textView10.setMaxWidth(C1621630sBy.LIZJ(100.0f));
                }
            } else {
                TextView textView11 = holder.g;
                if (textView11 != null) {
                    textView11.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
                }
                TextView textView12 = holder.h;
                if (textView12 != null) {
                    textView12.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
                }
            }
            if (C274870AjC.LIZJ(curRenderItem.LJII.LJFF)) {
                LinearLayout linearLayout = holder.o;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                TextView textView13 = holder.n;
                if (textView13 != null) {
                    textView13.setVisibility(0);
                }
                TextView textView14 = holder.n;
                if (textView14 != null) {
                    textView14.setText(curRenderItem.LJII.LJFF);
                }
                int i7 = curRenderItem.LJII.LJI;
                if (i7 != 2 && i7 != 4) {
                    if (i7 == 3) {
                        LinearLayout linearLayout2 = holder.o;
                        if (linearLayout2 != null) {
                            linearLayout2.setBackgroundResource(R.drawable.__res_0x7f085fad);
                        }
                        TextView textView15 = holder.n;
                        if (textView15 != null) {
                            textView15.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061c72));
                        }
                    } else {
                        LinearLayout linearLayout3 = holder.o;
                        if (linearLayout3 != null) {
                            linearLayout3.setBackgroundResource(R.drawable.__res_0x7f085fad);
                        }
                        TextView textView16 = holder.n;
                        if (textView16 != null) {
                            textView16.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061c72));
                        }
                    }
                } else {
                    LinearLayout linearLayout4 = holder.o;
                    if (linearLayout4 != null) {
                        linearLayout4.setBackgroundResource(R.drawable.__res_0x7f085fb6);
                    }
                    TextView textView17 = holder.n;
                    if (textView17 != null) {
                        textView17.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061c8b));
                    }
                }
            } else {
                LinearLayout linearLayout5 = holder.o;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(8);
                }
                TextView textView18 = holder.n;
                if (textView18 != null) {
                    textView18.setVisibility(8);
                }
            }
            holder.h2(curRenderItem);
            View view4 = holder.r;
            if (view4 != null) {
                view4.setVisibility(curRenderItem.LJFF.LIZ);
            }
            ImageView imageView = holder.i;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS19S0200000_6(holder, curRenderItem, 14));
            }
            View view5 = holder.e;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS19S0200000_6(holder, curRenderItem, 15));
            }
            if (C1414460mnp.LIZ()) {
                TextView textView19 = holder.j;
                if (textView19 != null) {
                    textView19.setVisibility(8);
                }
                ConstraintLayout constraintLayout = holder.k;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
            } else {
                TextView textView20 = holder.j;
                if (textView20 != null) {
                    textView20.setVisibility(0);
                }
                ConstraintLayout constraintLayout2 = holder.k;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
            }
            if (curRenderItem.LJII.LJII.isEmpty() && (textView = holder.f1389m) != null) {
                textView.setVisibility(8);
            }
            TextView textView21 = holder.f1389m;
            if (textView21 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView21, new ACListenerS19S0200000_6(holder, curRenderItem, 16));
            }
            TextView textView22 = holder.l;
            if (textView22 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView22, new ACListenerS19S0200000_6(holder, curRenderItem, 17));
            }
            TextView textView23 = holder.j;
            if (textView23 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView23, new ACListenerS19S0200000_6(holder, curRenderItem, 18));
            }
            View view6 = holder.r;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS43S0100000_6(holder, curRenderItem, 77));
            }
            ImageView imageView2 = holder.d;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS7S0300000_6(holder, curRenderItem, dataList, 7));
            }
            OpenAnnounceChooseConfig openAnnounceChooseConfig = holder.b;
            if (openAnnounceChooseConfig != null) {
                Map<String, String> map = openAnnounceChooseConfig.LJJ;
                if (map != null) {
                    str3 = map.get("ban_edit_when_select_mode");
                } else {
                    str3 = null;
                }
                if (Boolean.parseBoolean(str3)) {
                    View view7 = holder.c;
                    if (view7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS7S0300000_6(holder, curRenderItem, dataList, 8));
                    }
                    View view8 = holder.e;
                    if (view8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS7S0300000_6(holder, curRenderItem, dataList, 6));
                    }
                }
            }
            OpenAnnounceChooseConfig openAnnounceChooseConfig2 = holder.b;
            if (openAnnounceChooseConfig2 != null) {
                Map<String, String> map2 = openAnnounceChooseConfig2.LJJ;
                if (map2 != null) {
                    str2 = map2.get("hide_more_function_area");
                } else {
                    str2 = null;
                }
                if (Boolean.parseBoolean(str2)) {
                    ImageView imageView3 = holder.i;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    holder.i = null;
                }
            }
            OpenAnnounceChooseConfig openAnnounceChooseConfig3 = holder.b;
            if (openAnnounceChooseConfig3 != null) {
                Map<String, String> map3 = openAnnounceChooseConfig3.LJJ;
                if (map3 != null) {
                    str = map3.get("hide_share_entrance");
                } else {
                    str = null;
                }
                if (Boolean.parseBoolean(str)) {
                    TextView textView24 = holder.j;
                    if (textView24 != null) {
                        textView24.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout3 = holder.k;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(8);
                    }
                    View view9 = holder.v;
                    if (view9 != null) {
                        view9.setVisibility(8);
                    }
                    holder.j = null;
                    holder.k = null;
                    holder.v = null;
                }
            }
            AnnounceChooseViewModel vm = this.b;
            Intrinsics.checkNotNullParameter(vm, "vm");
            holder.w = vm;
            return;
        }
        if (!payloads.get(0).equals("radio")) {
            return;
        }
        holder.h2(this.a.get(i));
    }
}
