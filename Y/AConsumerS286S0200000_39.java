package Y;

import X.AbstractC1607270roo;
import X.C1603020rhx;
import X.C1607250rom;
import X.C19865812hJ;
import X.C19867612hb;
import X.C19867712hc;
import X.C19867812hd;
import X.C2257081DFv;
import X.InterfaceC1626610sK0;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.ugc.live.sdk.msg.network.HttpException;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class AConsumerS286S0200000_39 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS286S0200000_39 aConsumerS286S0200000_39, Object obj) {
        AbstractC1607270roo<C19867812hd, ? extends Exception> abstractC1607270rooLIZ;
        Response response = ((SsResponse) obj).raw();
        Intrinsics.checkNotNullExpressionValue(response, "response");
        if (response.isSuccessful()) {
            TypedInput body = response.getBody();
            if (body != null) {
                byte[] bytes = ((TypedByteArray) body).getBytes();
                List<Header> headers = response.getHeaders();
                if (headers == null) {
                    headers = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                for (Header it : headers) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    arrayList.add(new C1603020rhx(it.getName(), it.getValue()));
                }
                C19867712hc c19867712hc = new C19867712hc();
                c19867712hc.LIZ.LIZ = response.getStatus();
                String reason = response.getReason();
                C19867812hd c19867812hd = c19867712hc.LIZ;
                c19867812hd.LIZIZ = reason;
                c19867812hd.LIZJ = arrayList;
                c19867812hd.LIZLLL = bytes;
                abstractC1607270rooLIZ = new C1607250rom<>(c19867812hd);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
            }
        } else {
            String strLJ = ((C19867612hb) aConsumerS286S0200000_39.l0).LJ(response);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http post response failed, code: ");
            sb.append(response.getStatus());
            sb.append(". logId: ");
            sb.append(strLJ);
            C2257081DFv.LIZ(StringBuilderCache.release(sb));
            abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(response.getStatus(), strLJ));
        }
        ((InterfaceC1626610sK0) aConsumerS286S0200000_39.l1).LIZ(abstractC1607270rooLIZ);
    }

    public static final void accept$1(AConsumerS286S0200000_39 aConsumerS286S0200000_39, Object obj) {
        AbstractC1607270roo<C19867812hd, ? extends Exception> abstractC1607270rooLIZ;
        Response response = ((SsResponse) obj).raw();
        Intrinsics.checkNotNullExpressionValue(response, "response");
        if (response.isSuccessful()) {
            TypedInput body = response.getBody();
            if (body != null) {
                byte[] bytes = ((TypedByteArray) body).getBytes();
                List<Header> headers = response.getHeaders();
                if (headers == null) {
                    headers = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                for (Header h : headers) {
                    Intrinsics.checkNotNullExpressionValue(h, "h");
                    arrayList.add(new C1603020rhx(h.getName(), h.getValue()));
                }
                C19867712hc c19867712hc = new C19867712hc();
                c19867712hc.LIZ.LIZ = response.getStatus();
                String reason = response.getReason();
                C19867812hd c19867812hd = c19867712hc.LIZ;
                c19867812hd.LIZIZ = reason;
                c19867812hd.LIZJ = arrayList;
                c19867812hd.LIZLLL = bytes;
                abstractC1607270rooLIZ = new C1607250rom<>(c19867812hd);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
            }
        } else {
            String strLJ = ((C19867612hb) aConsumerS286S0200000_39.l0).LJ(response);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http post response failed, code: ");
            sb.append(response.getStatus());
            sb.append(". logId: ");
            sb.append(strLJ);
            C2257081DFv.LIZ(StringBuilderCache.release(sb));
            abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(response.getStatus(), strLJ));
        }
        ((InterfaceC1626610sK0) aConsumerS286S0200000_39.l1).LIZ(abstractC1607270rooLIZ);
    }

    public AConsumerS286S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
