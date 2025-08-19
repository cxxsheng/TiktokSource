package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.collect.HashBiMap;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733690v6i extends C1733670v6g {
    public final boolean LJFF;
    public final RecyclerView LJI;

    @Override // X.C1733670v6g
    public final boolean LIZIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.concurrent.CopyOnWriteArrayList, java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji>] */
    public C1733690v6i(ViewGroup rootView) {
        Emoji emojiLIZ;
        Emoji emojiLIZ2;
        List list;
        List list2;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJFF = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u9c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJI = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = C1733700v6j.LIZ;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        ?? r1 = C1733700v6j.LIZ;
        if (!r1.isEmpty()) {
            arrayList = r1;
        } else {
            String[] strArrV = PlatformAbility.LIZIZ.getAwemeMain().V();
            if (strArrV != null) {
                HashBiMap<String, String> hashBiMapLJJJIL = EmojiServiceImpl.LJJJJI().LJJJIL();
                for (String str : strArrV) {
                    String str2 = hashBiMapLJJJIL.get(str);
                    if (str2 != null && !new ArrayList().contains(str2) && (emojiLIZ = C1733700v6j.LIZ(str2)) != null) {
                        arrayList.add(emojiLIZ);
                    }
                    if (arrayList.size() == 8) {
                        break;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                C1733700v6j.LIZ.addAll(arrayList);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            linkedHashSet.addAll(arrayList2);
        }
        if (linkedHashSet.size() >= 8) {
            list = CollectionsKt___CollectionsKt.toList(linkedHashSet).subList(0, 8);
        } else {
            int size = 8 - linkedHashSet.size();
            if (size > 0) {
                try {
                    C1733730v6m[] c1733730v6mArr = (C1733730v6m[]) SettingsManager.getInstance().getValueSafely("private_msg_panel_emoji_list", C1733730v6m[].class, C1733710v6k.LIZ);
                    if (c1733730v6mArr != null && c1733730v6mArr.length != 0) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = ArrayIteratorKt.iterator(c1733730v6mArr);
                        while (it.hasNext()) {
                            String strLIZ = ((C1733730v6m) it.next()).LIZ();
                            if (strLIZ != null && (emojiLIZ2 = C1733700v6j.LIZ(strLIZ)) != null) {
                                arrayList3.add(emojiLIZ2);
                            }
                            if (arrayList3.size() == size) {
                                break;
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            linkedHashSet.addAll(arrayList3);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ima88", "gawrep2emcon", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (linkedHashSet.size() >= 8) {
                list = CollectionsKt___CollectionsKt.toList(linkedHashSet).subList(0, 8);
            } else {
                list = CollectionsKt___CollectionsKt.toList(linkedHashSet);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add("[惊喜]");
        arrayList4.add("[灵机一动]");
        arrayList4.add("[笑哭]");
        arrayList4.add("[泣不成声]");
        arrayList4.add("[鼓掌]");
        arrayList4.add("[爱心]");
        arrayList4.add("[666]");
        arrayList4.add("[赞]");
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Emoji emojiLIZ3 = C1733700v6j.LIZ((String) next);
            if (emojiLIZ3 != null) {
                arrayList5.add(emojiLIZ3);
            }
        }
        mutableList.addAll(arrayList5);
        if (mutableList.size() < 8) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error happen,no ");
            sb.append(8);
            sb.append(" emojis");
            IMLog.i("AwemeEmojiResManager", StringBuilderCache.release(sb));
        }
        if (mutableList.size() >= 8) {
            list2 = CollectionsKt___CollectionsKt.toList(mutableList).subList(0, 8);
        } else {
            list2 = CollectionsKt___CollectionsKt.toList(mutableList);
        }
        RecyclerView recyclerView = this.LJI;
        final int iDp2px = UnitUtils.dp2px(28.0d);
        final int iDp2px2 = UnitUtils.dp2px(24.0d);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDp2px, iDp2px2) { // from class: X.05US
            public final int a = 4;
            public final int b;
            public final int c;

            {
                this.b = iDp2px;
                this.c = iDp2px2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int i = this.a;
                int i2 = childAdapterPosition % i;
                int i3 = this.b;
                outRect.left = (i2 * i3) / i;
                outRect.right = i3 - (((i2 + 1) * i3) / i);
                if (childAdapterPosition >= i) {
                    outRect.top = this.c;
                }
            }
        });
        C1712470uYU c1712470uYU = new C1712470uYU();
        c1712470uYU.y = new ALambdaS610S0200000_34(list2, (List<? extends Emoji>) this, (C1733690v6i) 29);
        RecyclerView recyclerView2 = this.LJI;
        recyclerView2.setAdapter(c1712470uYU);
        recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getContext(), 4));
        c1712470uYU.submitList(list2, null);
    }
}
