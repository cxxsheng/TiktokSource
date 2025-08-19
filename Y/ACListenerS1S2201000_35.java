package Y;

import X.C1781100wLB;
import X.C1781110wLC;
import X.C1781280wLT;
import X.C1781290wLU;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.Node;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class ACListenerS1S2201000_35 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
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
        }
    }

    public static final void onClick$0(ACListenerS1S2201000_35 aCListenerS1S2201000_35, DialogInterface dialogInterface, int i) {
        String str;
        if (((C1781100wLB) aCListenerS1S2201000_35.l2).LLLLIL((Node) aCListenerS1S2201000_35.l3, aCListenerS1S2201000_35.i4)) {
            str = "success";
        } else {
            str = "fail";
        }
        BdpLogger.i("ProjectSettingFileManager_Adapter", "delete success");
        AppCompatActivity appCompatActivity = ((C1781100wLB) aCListenerS1S2201000_35.l2).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aCListenerS1S2201000_35.s0);
        sb.append(' ');
        sb.append(aCListenerS1S2201000_35.s1);
        sb.append(' ');
        sb.append(str);
        sb.append('.');
        C1781280wLT.LJFF(appCompatActivity, StringBuilderCache.release(sb));
    }

    public static final void onClick$1(ACListenerS1S2201000_35 aCListenerS1S2201000_35, DialogInterface dialogInterface, int i) {
        String str;
        if (((C1781110wLC) aCListenerS1S2201000_35.l2).LLLLIL((com.minigame.merge.miniapp.debug.filemanager.Node) aCListenerS1S2201000_35.l3, aCListenerS1S2201000_35.i4)) {
            str = "success";
        } else {
            str = "fail";
        }
        BdpLogger.i("ProjectSettingFileManager_Adapter", "delete success");
        AppCompatActivity appCompatActivity = ((C1781110wLC) aCListenerS1S2201000_35.l2).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        sb.append(aCListenerS1S2201000_35.s0);
        sb.append(' ');
        sb.append(aCListenerS1S2201000_35.s1);
        sb.append(' ');
        sb.append(str);
        sb.append('.');
        C1781290wLU.LJFF(appCompatActivity, StringBuilderCache.release(sb));
    }

    public ACListenerS1S2201000_35(Object obj, Object obj2, int i, String str, String str2, int i2) {
        this.$t = i2;
        this.l2 = obj;
        this.l3 = obj2;
        this.i4 = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
