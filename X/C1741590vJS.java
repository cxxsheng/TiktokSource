package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS71S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiPageLoadSetting;
import com.ss.android.ugc.aweme.emoji.manager.EmojiManagerActivity;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.InterpolatorUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0vJS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741590vJS extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public InterfaceC1742200vKR a;
    public boolean b;
    public List<Emoji> d;
    public Function0 g;
    public final LinkedHashMap<Emoji, Integer> c = new LinkedHashMap<>();
    public boolean e = false;
    public String h = "";
    public ACListenerS40S0100000_2 f = new ACListenerS40S0100000_2(this, 4561);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Emoji> list = this.d;
        if (list == null) {
            return 1;
        }
        return 1 + ((ArrayList) list).size();
    }

    public final List<Emoji> LLLLLIL() {
        ArrayList arrayList = new ArrayList();
        Iterator<Emoji> it = this.c.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final void setData(List<Emoji> list) {
        this.d = new ArrayList(list);
    }

    public final Emoji LLLLJI(int i) {
        return (Emoji) ((ArrayList) this.d).get(i - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.d == null || i == 0) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(this, 2));
    }

    public final int LLLLL(Emoji emoji) {
        Iterator<Emoji> it = this.c.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            if (it.next() == emoji) {
                break;
            }
        }
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public final void LLLLIL(int i) {
        Emoji emojiLLLLJI = LLLLJI(i);
        if (this.c.keySet().contains(emojiLLLLJI)) {
            this.e = false;
            this.c.remove(emojiLLLLJI);
            notifyItemChanged(i);
            Iterator<Integer> it = this.c.values().iterator();
            while (it.hasNext()) {
                notifyItemChanged(it.next().intValue(), 10000);
            }
        } else {
            this.e = true;
            this.c.put(emojiLLLLJI, Integer.valueOf(i));
            notifyItemChanged(i);
        }
        InterfaceC1742200vKR interfaceC1742200vKR = this.a;
        if (interfaceC1742200vKR != null) {
            C1742060vKD c1742060vKD = (C1742060vKD) interfaceC1742200vKR;
            if (c1742060vKD.LIZ.a.c.size() > 0) {
                TextView textView = c1742060vKD.LIZ.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1742060vKD.LIZ.getString(R.string.__res_0x7f112acf));
                sb.append("(");
                sb.append(c1742060vKD.LIZ.a.c.size());
                sb.append(")");
                textView.setText(StringBuilderCache.release(sb));
                EmojiManagerActivity emojiManagerActivity = c1742060vKD.LIZ;
                emojiManagerActivity.c.setEnabled(true);
                emojiManagerActivity.c.setAlpha(1.0f);
                emojiManagerActivity.d.setEnabled(true);
                emojiManagerActivity.d.setAlpha(1.0f);
                return;
            }
            EmojiManagerActivity emojiManagerActivity2 = c1742060vKD.LIZ;
            emojiManagerActivity2.c.setText(emojiManagerActivity2.getString(R.string.__res_0x7f112acf));
            c1742060vKD.LIZ.X3();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            C980703li c980703li = new C980703li(viewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c980703li.itemView, new ACListenerS71S0100000_34(this, 4));
            return c980703li;
        }
        C824030WEc c824030WEc = new C824030WEc(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c824030WEc.itemView, new View.OnLongClickListener() { // from class: X.0Bit
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC300160Bit.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC300160Bit viewOnLongClickListenerC300160Bit, View view) {
                Function0 function0;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC300160Bit.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.man.SelfEmojiAdapter$3", "com_ss_android_ugc_aweme_emoji_manager_SelfEmojiAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C1741590vJS c1741590vJS = viewOnLongClickListenerC300160Bit.a;
                boolean z = false;
                if (!c1741590vJS.b && (function0 = c1741590vJS.g) != null) {
                    function0.invoke();
                    int iIntValue = ((Integer) view.getTag()).intValue();
                    C1741590vJS c1741590vJS2 = viewOnLongClickListenerC300160Bit.a;
                    c1741590vJS2.notifyItemRangeChanged(0, c1741590vJS2.getItemCount(), 10);
                    viewOnLongClickListenerC300160Bit.a.LLLLIL(iIntValue);
                    AhaUtil.Companion.getClass();
                    Hardware.LIZ.vibrate().getClass();
                    C559490LqC.LIZIZ(25L);
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        return c824030WEc;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        char c;
        boolean z;
        if (viewHolder instanceof C980703li) {
            C980703li c980703li = (C980703li) viewHolder;
            List<Emoji> list = this.d;
            if (list != null && ((ArrayList) list).size() >= SelfEmojiPageLoadSetting.LIZ().LIZ()) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.b;
            c980703li.itemView.setClickable(true);
            if (!z2 && !z) {
                c980703li.a.setAlpha(1.0f);
            } else {
                c980703li.a.setAlpha(0.5f);
            }
        }
        if (viewHolder instanceof C824030WEc) {
            C824030WEc c824030WEc = (C824030WEc) viewHolder;
            int iLLLLL = -1;
            if (this.b) {
                if (this.c.keySet().contains(LLLLJI(i))) {
                    c = 1;
                    iLLLLL = LLLLL(LLLLJI(i));
                } else {
                    c = 2;
                }
            } else {
                c = 0;
            }
            c824030WEc.c = this.f;
            Emoji emojiLLLLJI = LLLLJI(i);
            boolean z3 = this.e;
            if (c == 0) {
                c824030WEc.b.setVisibility(8);
            } else if (2 == c) {
                c824030WEc.b.setText("");
                c824030WEc.b.setBackgroundResource(R.drawable.im_icon_im_self_emoji_unselected);
                c824030WEc.b.setVisibility(0);
            } else {
                c824030WEc.b.setText(Integer.toString(iLLLLL));
                c824030WEc.b.setVisibility(0);
                c824030WEc.b.setBackgroundResource(R.drawable.im_icon_im_self_emoji_selected);
                if (z3) {
                    DmtTextView dmtTextView = c824030WEc.b;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dmtTextView, "alpha", 0.0f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dmtTextView, "scaleX", 0.3f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(dmtTextView, "scaleY", 0.3f, 1.0f);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                    animatorSet.setInterpolator(InterpolatorUtil.LIZ(0.32f, 0.94f, 0.6f, 1.0f));
                    animatorSet.setDuration(300L);
                    animatorSet.start();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c824030WEc.itemView, c824030WEc.c);
            c824030WEc.itemView.setTag(Integer.valueOf(i));
            IIMMainProxy imMainProxy = IIMInternalService.CC.get().getImMainProxy();
            LoadParams.Builder builder = new LoadParams.Builder(c824030WEc.a);
            builder.LIZIZ.LIZIZ = emojiLLLLJI.getAnimateUrl();
            builder.LIZIZ.LJI = C1739600vGF.LJ(emojiLLLLJI);
            builder.LIZIZ(imMainProxy.userFrescoImCache().LIZ);
            C1883590z0U.LIZIZ(builder.LIZ());
            int itemViewType = getItemViewType(i);
            Context context = c824030WEc.itemView.getContext();
            if (itemViewType == 1) {
                View view = c824030WEc.itemView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f113aae));
                sb.append(", ");
                sb.append(context.getString(R.string.__res_0x7f11016b));
                view.setContentDescription(StringBuilderCache.release(sb));
                return;
            }
            View view2 = c824030WEc.itemView;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(context.getString(R.string.__res_0x7f113aad));
            sb2.append(", ");
            sb2.append(context.getString(R.string.__res_0x7f11016b));
            view2.setContentDescription(StringBuilderCache.release(sb2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i);
            return;
        }
        if (viewHolder instanceof C824030WEc) {
            if (10000 == ((Integer) list.get(0)).intValue()) {
                ((C824030WEc) viewHolder).b.setText(Integer.toString(LLLLL(LLLLJI(i))));
                return;
            } else {
                if (10 == ((Integer) list.get(0)).intValue()) {
                    C824030WEc c824030WEc = (C824030WEc) viewHolder;
                    c824030WEc.b.setText("");
                    c824030WEc.b.setBackgroundResource(R.drawable.im_icon_im_self_emoji_unselected);
                    c824030WEc.b.setVisibility(0);
                    return;
                }
                if (100 == ((Integer) list.get(0)).intValue()) {
                    ((C824030WEc) viewHolder).b.setVisibility(8);
                    return;
                }
            }
        }
        onBindViewHolder(viewHolder, i);
    }
}
