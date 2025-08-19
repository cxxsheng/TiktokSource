package Y;

import X.C0DU9;
import X.C1621630sBy;
import X.C357840Dtj;
import android.view.View;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog;
import com.bytedance.android.livesdk.widget.desc.CountDownWithDescTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public class AObjectS97S0101000_6 implements Observer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS97S0101000_6 aObjectS97S0101000_6, Object obj) {
        Integer num = (Integer) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("paomadeng");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("marqueeOffset:");
        sb.append(num);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        View view = (View) aObjectS97S0101000_6.l0;
        int iLIZIZ = C357840Dtj.LIZIZ(8);
        Intrinsics.checkNotNull(num);
        C0DU9.LJ(view, false, iLIZIZ, RangesKt___RangesKt.coerceAtLeast(num.intValue(), aObjectS97S0101000_6.i1 + C357840Dtj.LIZIZ(44)), 0, 0);
    }

    public static final void onChanged$2(AObjectS97S0101000_6 aObjectS97S0101000_6, Object obj) {
        Integer num = (Integer) obj;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("paomadeng");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("marqueeOffset:");
        sb.append(num);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        View view = (View) aObjectS97S0101000_6.l0;
        int iLIZIZ = C357840Dtj.LIZIZ(8);
        Intrinsics.checkNotNull(num);
        C0DU9.LJ(view, false, iLIZIZ, RangesKt___RangesKt.coerceAtLeast(num.intValue(), aObjectS97S0101000_6.i1 + C357840Dtj.LIZIZ(44)), 0, 0);
    }

    public static final void onChanged$0(AObjectS97S0101000_6 aObjectS97S0101000_6, Object obj) {
        Integer num = (Integer) obj;
        String strLJJIIJ = "";
        if (aObjectS97S0101000_6.i1 == 9) {
            ChatMatchDialog chatMatchDialog = (ChatMatchDialog) aObjectS97S0101000_6.l0;
            if (chatMatchDialog.isAnchor) {
                CountDownWithDescTextView countDownWithDescTextView = chatMatchDialog.matchGoBtn;
                if (countDownWithDescTextView != null) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119bce);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    countDownWithDescTextView.setDescText(strLJJIII);
                }
            } else {
                CountDownWithDescTextView countDownWithDescTextView2 = chatMatchDialog.matchGoBtn;
                if (countDownWithDescTextView2 != null) {
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119bce);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    if (num != null && !((ChatMatchDialog) aObjectS97S0101000_6.l0).isAnchor) {
                        strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119bc9, num.toString());
                    }
                    Intrinsics.checkNotNull(strLJJIIJ);
                    countDownWithDescTextView2.setDescTextWithCountDown(strLJJIII2, strLJJIIJ);
                }
            }
        } else {
            ChatMatchDialog chatMatchDialog2 = (ChatMatchDialog) aObjectS97S0101000_6.l0;
            if (chatMatchDialog2.isAnchor) {
                CountDownWithDescTextView countDownWithDescTextView3 = chatMatchDialog2.matchGoBtn;
                if (countDownWithDescTextView3 != null) {
                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119bc5);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                    countDownWithDescTextView3.setDescText(strLJJIII3);
                }
            } else {
                CountDownWithDescTextView countDownWithDescTextView4 = chatMatchDialog2.matchGoBtn;
                if (countDownWithDescTextView4 != null) {
                    String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119bc5);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                    if (num != null && !((ChatMatchDialog) aObjectS97S0101000_6.l0).isAnchor) {
                        strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119bc9, num.toString());
                    }
                    Intrinsics.checkNotNull(strLJJIIJ);
                    countDownWithDescTextView4.setDescTextWithCountDown(strLJJIII4, strLJJIIJ);
                }
            }
        }
        ((ChatMatchDialog) aObjectS97S0101000_6.l0).jumpIfNeed(num);
    }

    public AObjectS97S0101000_6(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
