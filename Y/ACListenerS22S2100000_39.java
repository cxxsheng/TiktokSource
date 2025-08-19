package Y;

import android.content.DialogInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ACListenerS22S2100000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS22S2100000_39(String str, Function0 function0, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = "退出";
        this.l2 = function0;
    }

    public static final void onClick$0(ACListenerS22S2100000_39 aCListenerS22S2100000_39, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aCListenerS22S2100000_39.s0);
        sb.append('[');
        sb.append(aCListenerS22S2100000_39.s1);
        sb.append(']');
        WorldTechMonitor.containerFlow(0L, "ClickBtn", StringBuilderCache.release(sb), null);
        Function0 function0 = (Function0) aCListenerS22S2100000_39.l2;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$1(ACListenerS22S2100000_39 aCListenerS22S2100000_39, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aCListenerS22S2100000_39.s0);
        sb.append('[');
        sb.append(aCListenerS22S2100000_39.s1);
        sb.append(']');
        WorldTechMonitor.containerFlow(0L, "ClickBtn", StringBuilderCache.release(sb), null);
        Function0 function0 = (Function0) aCListenerS22S2100000_39.l2;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$2(ACListenerS22S2100000_39 aCListenerS22S2100000_39, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aCListenerS22S2100000_39.s0);
        sb.append('[');
        sb.append(aCListenerS22S2100000_39.s1);
        sb.append(']');
        WorldTechMonitor.containerFlow(0L, "ClickBtn", StringBuilderCache.release(sb), null);
        Function0 function0 = (Function0) aCListenerS22S2100000_39.l2;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS22S2100000_39(String str, String str2, String str3, Function0<Unit> function0) {
        this.$t = function0;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }
}
