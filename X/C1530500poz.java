package X;

import com.bytedance.forest.chain.ResourceFetcherChain;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.chain.fetchers.MemoryFetcher;
import com.bytedance.forest.chain.fetchers.NewlyBuiltinFetcher;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.postprocessor.ResourceProcessChain;
import java.lang.reflect.GenericDeclaration;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0poz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530500poz {
    public static final /* synthetic */ int LIZ = 0;

    public static ResourceFetcherChain LIZ(Request request, Response response, ResourceProcessChain resourceProcessChain, C1530850ppY c1530850ppY) {
        GenericDeclaration genericDeclaration;
        LinkedList linkedList = new LinkedList();
        if (request.getOnlyOnline()) {
            request.setFetcherSequence(CollectionsKt__CollectionsKt.mutableListOf(FetcherType.CDN));
        } else if (request.getEnableMemoryCache()) {
            request.getFetcherSequence().add(0, FetcherType.MEMORY);
        }
        if (request.getFetcherSequence().isEmpty()) {
            C1530670ppG.LIZ(c1530850ppY.LJI, 6, "ResourceFetchScheduler", "Fetcher sequence is empty", true, null, "fetcher_sequence_empty_error", 16);
            request.setFetcherSequence(CollectionsKt___CollectionsKt.toMutableList((Collection) C1529550pnS.LIZLLL));
        }
        if (request.getDisableBuiltin()) {
            request.getFetcherSequence().remove(FetcherType.BUILTIN);
        }
        if (request.getDisableCdn()) {
            request.getFetcherSequence().remove(FetcherType.CDN);
        }
        if (request.getDisableOffline()) {
            request.getFetcherSequence().remove(FetcherType.GECKO);
        }
        Iterator<FetcherType> it = request.getFetcherSequence().iterator();
        while (it.hasNext()) {
            int i = C1529540pnR.LIZ[it.next().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            linkedList.add(CDNFetcher.class);
                        }
                    } else {
                        if (request.getUseGeckoNewlyBuiltin()) {
                            genericDeclaration = NewlyBuiltinFetcher.class;
                        } else {
                            genericDeclaration = BuiltinFetcher.class;
                        }
                        linkedList.add(genericDeclaration);
                    }
                } else {
                    linkedList.add(MemoryFetcher.class);
                }
            } else {
                linkedList.add(GeckoFetcher.class);
            }
        }
        return new ResourceFetcherChain(request, response, linkedList, resourceProcessChain, c1530850ppY);
    }
}
