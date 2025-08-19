package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.repository.tab.entity.CardPosition;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Map;

/* renamed from: X.0NPE, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NPE implements QModel {
    public final int a;
    public C0NJY b;
    public Integer c;
    public String d;
    public Map<String, ? extends Map<String, String>> e;
    public CardPosition f = CardPosition.NORMAL;
    public final C606080Nj9 g = new C606080Nj9();
    public C0NPA h;
    public ECHybridListStyleVO i;

    public String LIZ() {
        return null;
    }

    public WindowV2ProductItemVO LIZIZ() {
        return null;
    }

    public void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return this.a;
    }

    public C0NPE(int i) {
        this.a = i;
    }
}
