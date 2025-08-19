package Y;

import X.C02ID;
import X.C19VI;
import X.C19VL;
import X.C532140KnB;
import X.C532160KnD;
import X.C533930Kq4;
import X.C539050KyK;
import X.InterfaceC537610Kw0;
import X.InterfaceC537630Kw2;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.apibean.UploadImageResponse;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechSentence;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphs$1$1$1$1;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.ui.LoadingDialog;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes5.dex */
public class AConsumerS273S0200000_12 implements Consumer {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS273S0200000_12 aConsumerS273S0200000_12, Object obj) {
        LoadingDialog loadingDialog;
        FragmentActivity fragmentActivity = ((ImageSelectionMethod) aConsumerS273S0200000_12.l0).d;
        if (fragmentActivity != null && !fragmentActivity.isDestroyed() && (loadingDialog = (LoadingDialog) ((Ref.ObjectRef) aConsumerS273S0200000_12.l1).element) != null) {
            loadingDialog.dismiss();
        }
        if (obj instanceof UploadImageResponse) {
            ImageSelectionMethod imageSelectionMethod = (ImageSelectionMethod) aConsumerS273S0200000_12.l0;
            UploadImageResponse uploadImageResponse = (UploadImageResponse) obj;
            List<C02ID> listLJJLIIIJLLLLLLLZ = uploadImageResponse.LJJLIIIJLLLLLLLZ();
            Map<String, String> mapLJJLIIIJLJLI = uploadImageResponse.LJJLIIIJLJLI();
            imageSelectionMethod.getClass();
            InterfaceC537610Kw0 interfaceC537610Kw0 = (InterfaceC537610Kw0) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC537610Kw0.class);
            ArrayList arrayList = new ArrayList();
            if (listLJJLIIIJLLLLLLLZ != null) {
                for (C02ID c02id : listLJJLIIIJLLLLLLLZ) {
                    InterfaceC537630Kw2 interfaceC537630Kw2 = (InterfaceC537630Kw2) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC537630Kw2.class);
                    interfaceC537630Kw2.setUrl(c02id.LIZIZ());
                    interfaceC537630Kw2.setUri(c02id.LIZ());
                    arrayList.add(interfaceC537630Kw2);
                }
            }
            interfaceC537610Kw0.setImages(arrayList);
            interfaceC537610Kw0.setExtra(mapLJJLIIIJLJLI);
            CompletionBlock<InterfaceC537610Kw0> completionBlock = imageSelectionMethod.f;
            if (completionBlock != null) {
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC537610Kw0, null, 2, null);
            }
            imageSelectionMethod.d = null;
            imageSelectionMethod.e = null;
            imageSelectionMethod.f = null;
            return;
        }
        if (obj instanceof String) {
            ((ImageSelectionMethod) aConsumerS273S0200000_12.l0).LIZLLL(new C539050KyK<>(JSBImageResultCode.CANCEL, (String) null, 6));
        } else {
            ((ImageSelectionMethod) aConsumerS273S0200000_12.l0).LIZLLL(new C539050KyK<>(JSBImageResultCode.UPLOAD_TIMEOUT, (String) null, 6));
        }
    }

    public static final void accept$1(AConsumerS273S0200000_12 aConsumerS273S0200000_12, Object obj) {
        List<TextExtraStruct> textExtras;
        C532140KnB c532140KnB = (C532140KnB) obj;
        Consumer consumer = (Consumer) aConsumerS273S0200000_12.l0;
        if (consumer != null) {
            C19VI c19vi = (C19VI) aConsumerS273S0200000_12.l1;
            List<VisualSpeechParagraph> listLIZ = c532140KnB.LIZ();
            if (c19vi != null && c19vi.h == null && listLIZ != null && !listLIZ.isEmpty()) {
                c19vi.h = listLIZ;
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = listLIZ.size();
                int i = -1;
                int i2 = -2;
                int i3 = 0;
                for (VisualSpeechParagraph visualSpeechParagraph : listLIZ) {
                    int i4 = i3 + 1;
                    List<VisualSpeechSentence> sentences = visualSpeechParagraph.getSentences();
                    if (sentences != null && !sentences.isEmpty()) {
                        for (VisualSpeechSentence visualSpeechSentence : sentences) {
                            i++;
                            if (i - i2 >= 2 && (textExtras = visualSpeechSentence.getTextExtras()) != null && !textExtras.isEmpty()) {
                                TextExtraStruct textExtraStruct = textExtras.get(0);
                                textExtraStruct.setStart(textExtraStruct.getStart() + sb.length());
                                textExtraStruct.setEnd(textExtraStruct.getEnd() + sb.length());
                                arrayList4.add(textExtraStruct);
                                i2 = i;
                            }
                            visualSpeechSentence.setStartIndex(sb.length());
                            arrayList.add(0, Integer.valueOf(sb.length()));
                            arrayList2.add(0, Long.valueOf(visualSpeechSentence.getStartTime()));
                            arrayList3.add(0, visualSpeechSentence);
                            sb.append(visualSpeechSentence.getText());
                            visualSpeechSentence.setEndIndex(sb.length());
                            visualSpeechSentence.setParagraph(visualSpeechParagraph);
                        }
                        if (i3 != size - 1) {
                            linkedHashSet.add(Integer.valueOf(sb.length()));
                            sb.append("\n\n");
                        }
                    }
                    i3 = i4;
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c19vi.g = string;
                c19vi.i = arrayList4;
                if (size > 1) {
                    c19vi.j = linkedHashSet;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it = arrayList.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    ((Number) next).intValue();
                    linkedHashMap.put(next, arrayList3.get(i5));
                    i5++;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                Iterator it2 = arrayList2.iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    ((Number) next2).longValue();
                    linkedHashMap2.put(next2, arrayList3.get(i6));
                    i6++;
                }
                C533930Kq4 c533930Kq4 = c19vi.k;
                c533930Kq4.getClass();
                c533930Kq4.LIZ = linkedHashMap;
                c533930Kq4.LIZIZ = linkedHashMap2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("generateMap: indexMap: ");
                sb2.append(c533930Kq4.LIZ);
                C19VL.LIZIZ("VisualSpeechIterator", StringBuilderCache.release(sb2), false);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("generateMap: positionMap: ");
                sb3.append(c533930Kq4.LIZIZ);
                C19VL.LIZIZ("VisualSpeechIterator", StringBuilderCache.release(sb3), false);
            }
            BuildersKt__Builders_commonKt.launch$default(C532160KnD.b, null, null, new VisualSpeechRepository$paragraphs$1$1$1$1(consumer, c532140KnB, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS273S0200000_12(Object obj, ImageSelectionMethod imageSelectionMethod, Ref.ObjectRef<LoadingDialog> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = imageSelectionMethod;
    }
}
