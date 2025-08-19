package Y;

import X.C468610IJc;
import X.C468670IJi;
import X.C851920XNj;
import X.C851980XNp;
import X.InterfaceC851870XNe;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.network.BaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AConsumerS120S1100000_20 implements Consumer {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final void accept$1(AConsumerS120S1100000_20 aConsumerS120S1100000_20, Object obj) {
        Throwable th = (Throwable) obj;
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replay upload failed ");
        sb.append(th.getMessage());
        function3.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb));
        Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
        if (function2 != null) {
            function2.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", ((C851980XNp) aConsumerS120S1100000_20.l1).LJI), TuplesKt.to("client_type", String.valueOf(((C851980XNp) aConsumerS120S1100000_20.l1).LIZ)), TuplesKt.to("upload_type", ((C851980XNp) aConsumerS120S1100000_20.l1).LIZJ.getTypeName()), TuplesKt.to("trigger", ((C851980XNp) aConsumerS120S1100000_20.l1).LIZLLL.getTag()), TuplesKt.to("replay_count", String.valueOf(((C851980XNp) aConsumerS120S1100000_20.l1).LJIIIZ.size())), TuplesKt.to("enter_from", aConsumerS120S1100000_20.s0), TuplesKt.to("result", "failed_error"), TuplesKt.to("msg", String.valueOf(th.getMessage()))));
        }
    }

    public static final void accept$0(AConsumerS120S1100000_20 aConsumerS120S1100000_20, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        for (C851920XNj c851920XNj : ((C851980XNp) aConsumerS120S1100000_20.l1).LJIIIZ) {
            Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replay upload file name: ");
            sb.append(c851920XNj.LIZJ.getName());
            function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
            if (c851920XNj.LIZJ.exists()) {
                if (Intrinsics.areEqual(aConsumerS120S1100000_20.s0, "by_times")) {
                    InterfaceC851870XNe interfaceC851870XNe = ((C851980XNp) aConsumerS120S1100000_20.l1).LIZLLL;
                    if (!(interfaceC851870XNe instanceof C468610IJc) && !(interfaceC851870XNe instanceof C468670IJi)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c851920XNj.LIZJ);
                        Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("replay file deleted: ");
                        sb2.append(c851920XNj.LIZJ.getName());
                        function32.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb2));
                    }
                } else if (Intrinsics.areEqual(aConsumerS120S1100000_20.s0, "by_file")) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c851920XNj.LIZJ);
                    Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("replay file deleted: ");
                    sb3.append(c851920XNj.LIZJ.getName());
                    function33.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb3));
                }
            }
        }
        Function3<? super Integer, ? super String, ? super String, Unit> function34 = ReplayContext.LIZLLL;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("replay upload success ");
        sb4.append(baseResponse.status_msg);
        function34.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb4));
        Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
        if (function2 != null) {
            function2.invoke("replay_upload_function", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", ((C851980XNp) aConsumerS120S1100000_20.l1).LJI), TuplesKt.to("client_type", String.valueOf(((C851980XNp) aConsumerS120S1100000_20.l1).LIZ)), TuplesKt.to("upload_type", ((C851980XNp) aConsumerS120S1100000_20.l1).LIZJ.getTypeName()), TuplesKt.to("trigger", ((C851980XNp) aConsumerS120S1100000_20.l1).LIZLLL.getTag()), TuplesKt.to("enter_from", aConsumerS120S1100000_20.s0), TuplesKt.to("replay_count", String.valueOf(((C851980XNp) aConsumerS120S1100000_20.l1).LJIIIZ.size())), TuplesKt.to("result", "success")));
        }
    }

    public AConsumerS120S1100000_20(C851980XNp c851980XNp, String str, int i) {
        this.$t = i;
        this.l1 = c851980XNp;
        this.s0 = str;
    }
}
