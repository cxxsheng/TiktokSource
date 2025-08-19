package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0No4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC609130No4 extends QFragmentPresenter {
    public final ArrayList<AbstractC609120No3<?>> a;
    public final ArrayList<Integer> b;
    public boolean c;
    public final List<ECRitTag> d;
    public final Map<String, Object> e;
    public final List<String> f;
    public final List<Map<String, String>> g;
    public final C609230NoE h;

    public abstract InterfaceC609110No2 LLJL();

    public abstract InterfaceC608690NnM LLJLIL();

    public QModel LLJLLL(QModel qModel) {
        return qModel;
    }

    public InterfaceC609170No8 LLJLILLLLZIIL() {
        return new InterfaceC609170No8() { // from class: X.0No6
            @Override // X.InterfaceC609170No8
            public final void LIZIZ(WindowV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            }

            @Override // X.InterfaceC609170No8
            public final Set<EventTags> LIZ() {
                return new LinkedHashSet();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        if (this.c) {
            Iterator<AbstractC609120No3<?>> it = this.a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AbstractC609120No3<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.unbind();
            }
            this.c = false;
        }
    }

    public final void LLJJL(AbstractC609120No3 presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a.add(presenter);
        this.b.add(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC609130No4(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.d = new ArrayList();
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        this.g = new ArrayList();
        new HashSet();
        this.h = new C609230NoE();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onBind(QModel qModel) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbstractC609120No3 abstractC609120No3 = (AbstractC609120No3) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
            if (abstractC609120No3 != null) {
                InterfaceC609110No2 interfaceC609110No2LLJL = LLJL();
                Intrinsics.checkNotNullParameter(interfaceC609110No2LLJL, "<set-?>");
                abstractC609120No3.b = interfaceC609110No2LLJL;
                InterfaceC608690NnM interfaceC608690NnMLLJLIL = LLJLIL();
                Intrinsics.checkNotNullParameter(interfaceC608690NnMLLJLIL, "<set-?>");
                abstractC609120No3.a = interfaceC608690NnMLLJLIL;
                abstractC609120No3.c = new InterfaceC609180No9() { // from class: X.0No5
                    @Override // X.InterfaceC609180No9
                    public final void LIZ(WindowV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams, List<String> tagCodeList, List<? extends Map<String, String>> highlightTagCode, EventTags tag) {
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
                        InterfaceC609170No8 interfaceC609170No8LLJLILLLLZIIL = this.LIZ.LLJLILLLLZIIL();
                        interfaceC609170No8LLJLILLLLZIIL.LIZ().remove(tag);
                        if (interfaceC609170No8LLJLILLLLZIIL.LIZ().size() == 0) {
                            AbstractC609130No4 abstractC609130No4 = this.LIZ;
                            Map<String, Object> map = abstractC609130No4.e;
                            map.put("tag_code_list", abstractC609130No4.f);
                            map.put("highlight_tag_code", ECHybridGsonUtilKt.toJSONString(abstractC609130No4.g));
                            AbstractC609130No4 abstractC609130No42 = this.LIZ;
                            interfaceC609170No8LLJLILLLLZIIL.LIZIZ(item, abstractC609130No42.d, abstractC609130No42.e);
                        }
                    }
                };
                abstractC609120No3.d = this.h;
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
                if (num != null) {
                    num.intValue();
                    if (num.intValue() == 0) {
                        abstractC609120No3.bind(LLJLLL(qModel), getView(), getQContext().getUiManager());
                    } else {
                        QModel qModelLLJLLL = LLJLLL(qModel);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), num.intValue());
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.View");
                        abstractC609120No3.bind(qModelLLJLLL, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, getQContext().getUiManager());
                    }
                }
            }
        }
        this.c = true;
    }
}
