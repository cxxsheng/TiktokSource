package X;

import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.postprocessor.PostProcessRequest;
import com.bytedance.forest.postprocessor.ProcessableData;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* renamed from: X.0pnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529640pnb<T> extends Response {
    public ProcessedData<T> LJIJJLI;
    public boolean LJIL;

    public C1529640pnb() {
        throw null;
    }

    @Override // com.bytedance.forest.model.Response
    public final void LJII() {
        ProcessedData<T> processedData = this.LJIJJLI;
        if (processedData != null) {
            processedData.tryLoadToMemory$forest_release(this);
        } else {
            super.LJII();
        }
    }

    public final T LJIJ() {
        ProcessedData<T> processedData = this.LJIJJLI;
        if (processedData != null) {
            return processedData.getData();
        }
        return null;
    }

    @Override // com.bytedance.forest.model.Response
    public final byte[] provideBytes() {
        ProcessedData<T> processedData = this.LJIJJLI;
        if (processedData != null) {
            return processedData.provideBytes();
        }
        return super.provideBytes();
    }

    @Override // com.bytedance.forest.model.Response
    public final InputStream provideInputStream() {
        ProcessedData<T> processedData = this.LJIJJLI;
        if (processedData != null) {
            return processedData.provideInputStream(this);
        }
        return super.provideInputStream();
    }

    @Override // com.bytedance.forest.model.Response
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{response: ");
        sb.append(super.toString());
        sb.append(", processedData:");
        sb.append(this.LJIJJLI);
        return StringBuilderCache.release(sb);
    }

    public final void LJIJI(ProcessedData<T> processedData) {
        if (processedData != null) {
            this.LJIL = true;
            LJIILIIL(processedData);
        } else {
            this.LJIL = false;
        }
        this.LJIJJLI = processedData;
    }

    public C1529640pnb(Response response, PostProcessRequest postProcessRequest) {
        super(response, (C1530670ppG) null);
        LJIJI(null);
        this.LJIL = false;
        this.LJIILLIIL = postProcessRequest;
    }

    public C1529640pnb(Response response, ProcessedData<T> processedData) {
        boolean z;
        PostProcessRequest postProcessRequest;
        super(response, (C1530670ppG) null);
        LJIJI(processedData);
        if (processedData != null) {
            z = true;
        } else {
            z = false;
        }
        this.LJIL = z;
        Request request = response.LJIILLIIL;
        PostProcessRequest postProcessRequest2 = (PostProcessRequest) (request instanceof PostProcessRequest ? request : null);
        if (postProcessRequest2 != null) {
            postProcessRequest = new PostProcessRequest(postProcessRequest2);
        } else {
            Request request2 = this.LJIILLIIL;
            ForestPostProcessor.Companion.getClass();
            postProcessRequest = new PostProcessRequest(request2, new ForestPostProcessor<Object>() { // from class: X.0ple
                @Override // com.bytedance.forest.postprocessor.ForestPostProcessor
                public final ProcessedData<Object> onProcess(ProcessableData processableData) {
                    throw new IllegalStateException("A fake processor can not be performed");
                }
            });
        }
        this.LJIILLIIL = postProcessRequest;
    }
}
