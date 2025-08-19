package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712330uYG extends BaseAdapter {
    public final int a;
    public final Function1<C1720340ulB, Unit> b;
    public final List<C1720340ulB> c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int i = C1712390uYM.g;
        return C1712390uYM.g * 4;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        try {
            return this.c.get(i);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.lon28.had.emo14", "git", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            IMLog.LIZJ("hades->empty list!");
            return new C1712350uYI();
        }
    }

    public C1712330uYG(List data, int i, Function1 itemClickListener) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = i;
        this.b = itemClickListener;
        if (data.isEmpty()) {
            arrayList = new ArrayList();
        } else {
            int count = getCount() - 1;
            int count2 = i != 0 ? (getCount() - 1) * i : 0;
            int i2 = count2 + count;
            List listSubList = data.subList(count2, i2 > data.size() ? data.size() : i2);
            arrayList = new ArrayList();
            arrayList.addAll(listSubList);
            while (arrayList.size() < count) {
                arrayList.add(new C1712350uYI());
            }
            arrayList.add(new C1720340ulB() { // from class: X.0uYH
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ret.size->");
            sb.append(arrayList.size());
            sb.append(",      pageIndex->");
            sb.append(this.a);
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
        this.c = arrayList;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Exception {
        Context context;
        C1720340ulB c1720340ulB;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            Object item = getItem(i);
            if ((item instanceof C1720340ulB) && (c1720340ulB = (C1720340ulB) item) != null) {
                C04FW c04fw = new C04FW(context);
                c04fw.setTag(c1720340ulB);
                c04fw.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f08490b));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(HadesEmojiWindowManager.LJJII, HadesEmojiWindowManager.LJJIII);
                int i2 = HadesEmojiWindowManager.LJJI;
                int i3 = HadesEmojiWindowManager.LJJIFFI;
                c04fw.setPadding(i2, i3, i2, i3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04fw, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c04fw, new ACListenerS16S0200000_2(this, c04fw, 634));
                if (c1720340ulB instanceof C1712350uYI) {
                    c04fw.setContentDescription("");
                    c04fw.getSmallEmojiView().setVisibility(8);
                } else if (c1720340ulB instanceof C1712340uYH) {
                    Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_hades_panel_collapse_icon);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                        c04fw.getSmallEmojiView().getRotationX();
                        c04fw.getSmallEmojiView().setImageDrawable(drawable);
                        c04fw.setContentDescription("收起点赞面板");
                        return c04fw;
                    }
                } else {
                    c04fw.setContentDescription(c1720340ulB.getText());
                    EmojiServiceProxy.get().LJI();
                    HadesEmojiResManager.LIZ.LIZJ(c04fw.getSmallEmojiView(), c1720340ulB);
                    return c04fw;
                }
                return c04fw;
            }
            throw new Exception("any is not HadesEmoji!");
        }
        throw new Exception("context is null!");
    }
}
