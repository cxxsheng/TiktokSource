package X;

import com.bytedance.forest.model.Response;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.postprocessor.ProcessableData;
import com.bytedance.forest.postprocessor.ProcessedData;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0pm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1528690pm4 extends ForestPostProcessor<Response> {
    public abstract void onBuiltinProcess(Response response);

    @Override // com.bytedance.forest.postprocessor.ForestPostProcessor
    public void onPostProcess$forest_release(ProcessableData processableData) {
    }

    public AbstractC1528690pm4() {
        this(true);
    }

    public AbstractC1528690pm4(boolean z) {
        super(z);
    }

    @Override // com.bytedance.forest.postprocessor.ForestPostProcessor
    public ProcessedData<Response> onProcess(ProcessableData processableData) {
        Response response = processableData.LJIIIIZZ;
        onBuiltinProcess(response);
        AbstractC1530570pp6 abstractC1530570pp6LJFF = response.LJFF();
        int iCoerceAtLeast = 1;
        if (abstractC1530570pp6LJFF != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(abstractC1530570pp6LJFF.size(), 1);
        }
        return new ProcessedData<>(iCoerceAtLeast, response);
    }
}
