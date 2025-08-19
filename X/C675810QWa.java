package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.dialog.LikeReadDetailDialogV3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675810QWa extends AbstractC675860QWf {
    public Map<Integer, View> e;
    public String f;
    public final C675820QWb g;
    public Map<String, ? extends List<? extends C1707080uPn>> h;
    public C1707090uPo j;

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/readedpage/hades/dialog/HadesDetailFragmentV3";
    }

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HadesDetailFragmentV3";
    }

    @Override // X.AbstractC675860QWf
    public final int uV() {
        return R.string.__res_0x7f1143a7;
    }

    @Override // X.AbstractC675860QWf
    public final void _$_clearFindViewByIdCache() {
        this.e.clear();
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.h = MapsKt__MapsKt.emptyMap();
        _$_clearFindViewByIdCache();
    }

    public C675810QWa() {
        super(false);
        this.e = new LinkedHashMap();
        this.f = "";
        this.g = new C675820QWb(this);
        this.h = MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC675860QWf
    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void vV(String currentKey) {
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        if (Intrinsics.areEqual(this.f, currentKey)) {
            return;
        }
        this.f = currentKey;
        C1707090uPo c1707090uPo = this.j;
        C1707090uPo c1707090uPo2 = null;
        if (c1707090uPo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("likeBottomAdapter");
            c1707090uPo = null;
        }
        ArrayList arrayList = new ArrayList();
        List<? extends C1707080uPn> listEmptyList = this.h.get(currentKey);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList);
        arrayList.add(new C1707100uPp());
        arrayList.add(new C1707100uPp());
        c1707090uPo.setData(arrayList);
        C1707090uPo c1707090uPo3 = this.j;
        if (c1707090uPo3 != null) {
            c1707090uPo2 = c1707090uPo3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("likeBottomAdapter");
        }
        c1707090uPo2.notifyDataSetChanged();
        ((RecyclerView) _$_findCachedViewById(R.id.yfj)).scrollToPosition(0);
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1707090uPo c1707090uPo;
        Object next;
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            arguments.getLong("key_messge_id");
            Intrinsics.checkNotNullExpressionValue(arguments.getString("key_message_uuid", ""), "getString(...)");
            Intrinsics.checkNotNullExpressionValue(arguments.getString("key_conversation_id", ""), "getString(...)");
            String string = arguments.getString("current_emoji_key", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = string;
        }
        LikeReadDetailDialogV3.Companion.getClass();
        Map<String, ? extends List<? extends C1707080uPn>> map = LikeReadDetailDialogV3.likeItemMap;
        this.h = map;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, ? extends List<? extends C1707080uPn>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        Map<String, ? extends List<? extends C1707080uPn>> map2 = this.h;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
        Iterator<T> it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), Integer.valueOf(((List) entry.getValue()).size()));
        }
        int length = str.length();
        Object objFirst = str;
        if (length == 0) {
            objFirst = str;
            if (!arrayList.isEmpty()) {
                objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList);
            }
        }
        C675820QWb c675820QWb = this.g;
        RecyclerView tabRecyclerView = (RecyclerView) _$_findCachedViewById(R.id.zwv);
        String initEmojiKey = (String) objFirst;
        c675820QWb.getClass();
        Intrinsics.checkNotNullParameter(tabRecyclerView, "tabRecyclerView");
        Intrinsics.checkNotNullParameter(initEmojiKey, "initEmojiKey");
        Context context = tabRecyclerView.getContext();
        tabRecyclerView.setVisibility(0);
        ViewCompat.setNestedScrollingEnabled(tabRecyclerView, false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(0);
        tabRecyclerView.setLayoutManager(linearLayoutManager);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (true) {
            c1707090uPo = null;
            if (!it3.hasNext()) {
                break;
            }
            String str2 = (String) it3.next();
            EmojiServiceProxy.get().LJI();
            C1720340ulB c1720340ulBLIZLLL = HadesEmojiResManager.LIZ.LIZLLL(str2);
            if (c1720340ulBLIZLLL != null) {
                Integer num = (Integer) linkedHashMap.get(str2);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Intrinsics.areEqual(str2, initEmojiKey);
                arrayList2.add(new C674910QSo(c1720340ulBLIZLLL, iIntValue));
            }
        }
        Intrinsics.checkNotNull(context);
        C674900QSn c674900QSn = new C674900QSn(context, initEmojiKey, c675820QWb.LIZ);
        c674900QSn.d = arrayList2;
        tabRecyclerView.setAdapter(c674900QSn);
        Iterator it4 = arrayList2.iterator();
        while (true) {
            if (it4.hasNext()) {
                next = it4.next();
                if (Intrinsics.areEqual(((C674910QSo) next).LIZ.getText(), initEmojiKey)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        linearLayoutManager.scrollToPosition(CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) arrayList2, next));
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.j = new C1707090uPo(context2, false, true);
        ((RecyclerView) _$_findCachedViewById(R.id.yfj)).setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.yfj);
        C1707090uPo c1707090uPo2 = this.j;
        if (c1707090uPo2 != null) {
            c1707090uPo = c1707090uPo2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("likeBottomAdapter");
        }
        recyclerView.setAdapter(c1707090uPo);
        vV(initEmojiKey);
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ab4, viewGroup, false);
    }
}
