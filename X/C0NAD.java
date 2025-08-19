package X;

import X.C0NAD;
import X.C0NAZ;
import X.C0NBC;
import X.C593820NAr;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateBundleOption;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAD extends C0NAW<Object> {
    public static volatile boolean LJII;
    public static final CopyOnWriteArrayList<String> LJIIIIZZ = new CopyOnWriteArrayList<>();
    public final C0NAP LIZLLL;
    public final List<C0NAG> LJ;
    public final boolean LJFF;
    public final C0NAZ<String, Pair<Object, Boolean>> LJI;

    @Override // X.C0NAF
    public final Object LIZIZ(Map<String, ? extends Object> map) {
        return null;
    }

    public final void LIZLLL(final IECNativeDataEngine iECNativeDataEngine) {
        for (final C0NAG c0nag : this.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL.LJFF);
            sb.append('_');
            sb.append(c0nag.LIZ());
            String strRelease = StringBuilderCache.release(sb);
            if (c0nag.LIZ() != null) {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = LJIIIIZZ;
                if (!copyOnWriteArrayList.contains(strRelease)) {
                    copyOnWriteArrayList.add(strRelease);
                    this.LIZLLL.LJI.submit(new Runnable() { // from class: X.0NAE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final int iIntValue;
                            final C0NAD c0nad = this.a;
                            IECNativeDataEngine iECNativeDataEngine2 = iECNativeDataEngine;
                            final String strLIZ = c0nag.LIZ();
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            Integer numLIZIZ = c0nag.LIZIZ();
                            if (numLIZIZ != null) {
                                iIntValue = numLIZIZ.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            c0nad.getClass();
                            if (!C0NAY.LIZ(strLIZ) && strLIZ.length() != 0) {
                                Lazy lazy = ECMallLogUtil.LIZ;
                                C0NBC c0nbc = C0NBC.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("start decode, timestamp = ");
                                sb2.append(System.currentTimeMillis());
                                sb2.append(", geckoUrl = ");
                                sb2.append(strLIZ);
                                ECMallLogUtil.LIZLLL(c0nbc, StringBuilderCache.release(sb2));
                                iECNativeDataEngine2.LJFF(strLIZ, new Function4<Boolean, Throwable, String, byte[], Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.preload.MallPreDecode$cardDecode$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str, byte[] bArr) {
                                        byte[] bArr2 = bArr;
                                        if (!bool.booleanValue()) {
                                            Lazy lazy2 = ECMallLogUtil.LIZ;
                                            C0NBC c0nbc2 = C0NBC.LIZIZ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("decode failed, timestamp = ");
                                            sb3.append(System.currentTimeMillis());
                                            sb3.append(", url = ");
                                            sb3.append(strLIZ);
                                            ECMallLogUtil.LIZLLL(c0nbc2, StringBuilderCache.release(sb3));
                                        } else {
                                            C593820NAr c593820NAr = C593820NAr.LIZ;
                                            int i = iIntValue;
                                            c593820NAr.getClass();
                                            if (bArr2 != null) {
                                                TemplateBundleOption.Builder builder = new TemplateBundleOption.Builder();
                                                builder.setContextPoolSize(i);
                                                TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bArr2, builder.build());
                                                if (templateBundleFromTemplate.isValid()) {
                                                    String str2 = strLIZ;
                                                    C0NAD c0nad2 = c0nad;
                                                    Lazy lazy3 = ECMallLogUtil.LIZ;
                                                    C0NBC c0nbc3 = C0NBC.LIZIZ;
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("save decode, timestamp = ");
                                                    sb4.append(System.currentTimeMillis());
                                                    sb4.append(", url = ");
                                                    sb4.append(str2);
                                                    ECMallLogUtil.LIZLLL(c0nbc3, StringBuilderCache.release(sb4));
                                                    C0NAZ<String, Pair<Object, Boolean>> cacheMap = c0nad2.LJI;
                                                    Pair<Object, Boolean> pair = new Pair<>(templateBundleFromTemplate, Boolean.valueOf(c0nad2.LJFF));
                                                    boolean z = c0nad2.LIZLLL.LIZLLL;
                                                    Intrinsics.checkNotNullParameter(cacheMap, "cacheMap");
                                                    if (str2 != null) {
                                                        if (z) {
                                                            cacheMap.LIZ(str2, pair);
                                                        } else {
                                                            synchronized (cacheMap) {
                                                                cacheMap.LIZIZ.put(str2, pair);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }
    }

    public C0NAD(C0NAP taskContext, List<C0NAG> cardList, boolean z) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LIZLLL = taskContext;
        this.LJ = cardList;
        this.LJFF = z;
        this.LJI = C0NAY.LIZ;
    }
}
