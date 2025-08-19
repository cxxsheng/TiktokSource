package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.store.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC605080NhX extends QFragmentPresenter {
    public final ArrayList<AbstractC605140Nhd<?>> a;
    public final ArrayList<Integer> b;
    public boolean c;
    public final List<ECRitTag> d;
    public final Map<String, Object> e;
    public final List<String> f;
    public final List<Map<String, String>> g;
    public final HashSet<String> h;
    public final C604940NhJ i;

    public InterfaceC604800Nh5 LLJL() {
        return null;
    }

    public abstract InterfaceC605310Nhu LLJLIL();

    public abstract InterfaceC605120Nhb LLJLILLLLZIIL();

    public InterfaceC605270Nhq LLJLLL() {
        return new InterfaceC605270Nhq() { // from class: X.0Nhn
            @Override // X.InterfaceC605270Nhq
            public final void LIZIZ(StoreV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            }

            @Override // X.InterfaceC605270Nhq
            public final Set<EventTags> LIZ() {
                return new LinkedHashSet();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        if (this.c) {
            Iterator<AbstractC605140Nhd<?>> it = this.a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AbstractC605140Nhd<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.unbind();
            }
            this.c = false;
        }
    }

    public final void LLJJL(AbstractC605140Nhd presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a.add(presenter);
        this.b.add(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC605080NhX(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.d = new ArrayList();
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashSet<>();
        this.i = new C604940NhJ();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbstractC605140Nhd<?> abstractC605140Nhd = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(abstractC605140Nhd, "get(...)");
            AbstractC605140Nhd<?> abstractC605140Nhd2 = abstractC605140Nhd;
            InterfaceC605310Nhu interfaceC605310NhuLLJLIL = LLJLIL();
            abstractC605140Nhd2.getClass();
            Intrinsics.checkNotNullParameter(interfaceC605310NhuLLJLIL, "<set-?>");
            abstractC605140Nhd2.b = interfaceC605310NhuLLJLIL;
            InterfaceC605120Nhb interfaceC605120NhbLLJLILLLLZIIL = LLJLILLLLZIIL();
            Intrinsics.checkNotNullParameter(interfaceC605120NhbLLJLILLLLZIIL, "<set-?>");
            abstractC605140Nhd2.a = interfaceC605120NhbLLJLILLLLZIIL;
            abstractC605140Nhd2.d = LLJL();
            abstractC605140Nhd2.c = new InterfaceC605380Ni1() { // from class: X.0Nha
                @Override // X.InterfaceC605380Ni1
                public final void LIZ(StoreV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams, List<String> tagCodeList, List<? extends Map<String, String>> highlightTagCode, EventTags tag) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                    Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                    Intrinsics.checkNotNullParameter(tagCodeList, "tagCodeList");
                    Intrinsics.checkNotNullParameter(highlightTagCode, "highlightTagCode");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ((ArrayList) this.LIZ.d).addAll(ritTagList);
                    this.LIZ.e.putAll(eventParams);
                    ((ArrayList) this.LIZ.f).addAll(tagCodeList);
                    ((ArrayList) this.LIZ.g).addAll(highlightTagCode);
                    InterfaceC605270Nhq interfaceC605270NhqLLJLLL = this.LIZ.LLJLLL();
                    interfaceC605270NhqLLJLLL.LIZ().remove(tag);
                    if (interfaceC605270NhqLLJLLL.LIZ().size() == 0) {
                        if (interfaceC605270NhqLLJLLL instanceof C604870NhC) {
                            if (this.LIZ.h.contains(item.a)) {
                                return;
                            }
                            AbstractC605080NhX abstractC605080NhX = this.LIZ;
                            Map<String, Object> map = abstractC605080NhX.e;
                            map.put("tag_code_list", abstractC605080NhX.f);
                            map.put("highlight_tag_code", ECHybridGsonUtilKt.toJSONString(abstractC605080NhX.g));
                            AbstractC605080NhX abstractC605080NhX2 = this.LIZ;
                            ((C604870NhC) interfaceC605270NhqLLJLLL).LIZIZ(item, abstractC605080NhX2.d, abstractC605080NhX2.e);
                            this.LIZ.h.add(item.a);
                            return;
                        }
                        AbstractC605080NhX abstractC605080NhX3 = this.LIZ;
                        Map<String, Object> map2 = abstractC605080NhX3.e;
                        map2.put("tag_code_list", abstractC605080NhX3.f);
                        map2.put("highlight_tag_code", ECHybridGsonUtilKt.toJSONString(abstractC605080NhX3.g));
                        AbstractC605080NhX abstractC605080NhX4 = this.LIZ;
                        interfaceC605270NhqLLJLLL.LIZIZ(item, abstractC605080NhX4.d, abstractC605080NhX4.e);
                    }
                }
            };
            abstractC605140Nhd2.e = this.i;
            Integer num = this.b.get(i);
            if (num != null && num.intValue() == 0) {
                abstractC605140Nhd2.bind(qModel, getView(), getQContext().getUiManager());
            } else {
                View view = getView();
                Integer num2 = this.b.get(i);
                Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, num2.intValue());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.View");
                abstractC605140Nhd2.bind(qModel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, getQContext().getUiManager());
            }
        }
        this.c = true;
    }
}
