package Y;

import X.C0QQ5;
import X.C695070R8c;
import X.C702060RYz;
import X.C704000Rch;
import X.InterfaceC690230Qva;
import android.app.Activity;
import android.content.Intent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.SearchPageActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ARunnableS153S0200000_16 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        ((DmtTextView) aRunnableS153S0200000_16.l0).setText(((C0QQ5) aRunnableS153S0200000_16.l1).getFailureCause().toString());
    }

    public static final void run$1(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        DmtTextView dmtTextView = (DmtTextView) aRunnableS153S0200000_16.l0;
        C0QQ5 c0qq5 = (C0QQ5) aRunnableS153S0200000_16.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progress: ");
        sb.append(c0qq5.getProgress());
        dmtTextView.setText(StringBuilderCache.release(sb));
    }

    public static final void run$2(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        DmtTextView dmtTextView = (DmtTextView) aRunnableS153S0200000_16.l0;
        C0QQ5 c0qq5 = (C0QQ5) aRunnableS153S0200000_16.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progress: ");
        sb.append(c0qq5.getProgress());
        dmtTextView.setText(StringBuilderCache.release(sb));
    }

    public static final void run$3(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        ((DmtTextView) aRunnableS153S0200000_16.l0).setText(((C0QQ5) aRunnableS153S0200000_16.l1).getFailureCause().toString());
    }

    public static final void run$5(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        C704000Rch c704000Rch = (C704000Rch) aRunnableS153S0200000_16.l0;
        Function0 function0 = (Function0) aRunnableS153S0200000_16.l1;
        if (c704000Rch.LIZJ.remove(function0)) {
            function0.invoke();
        }
    }

    public static final void run$6(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        C695070R8c c695070R8c = (C695070R8c) aRunnableS153S0200000_16.l0;
        ObjectContainer objectContainer = (ObjectContainer) aRunnableS153S0200000_16.l1;
        c695070R8c.getClass();
        ObjectContainerExtensionsKt.LIZIZ(objectContainer, InterfaceC690230Qva.class, new AObjectS307S0100000_16(c695070R8c, 20));
    }

    public static final void run$7(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        Activity activity = (Activity) aRunnableS153S0200000_16.l0;
        Intent intent = (Intent) aRunnableS153S0200000_16.l1;
        try {
            C702060RYz.LJIILIIL(activity, intent);
        } finally {
            C702060RYz.LJ.set(false);
        }
    }

    public static final void run$8(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        SearchPageActivity searchPageActivity = (SearchPageActivity) aRunnableS153S0200000_16.l0;
        EditText editText = (EditText) aRunnableS153S0200000_16.l1;
        searchPageActivity.getClass();
        if (editText != null) {
            editText.requestFocus();
            ((InputMethodManager) searchPageActivity.getSystemService("input_method")).showSoftInput(editText, 0);
        }
    }

    public static final void run$4(ARunnableS153S0200000_16 aRunnableS153S0200000_16) {
        Intent intent = (Intent) aRunnableS153S0200000_16.l0;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aRunnableS153S0200000_16.l1;
        RapidRedPacketModel rapidRedPacketModel = (RapidRedPacketModel) intent.getParcelableExtra("game_red_pack");
        if (rapidRedPacketModel != null) {
            videoPublishEditModel.redPackGameModel = rapidRedPacketModel;
        }
        videoPublishEditModel.isShowRedPackSticker = intent.getBooleanExtra("is_show_red_pack_sticker", false);
        videoPublishEditModel.lowQualityModel = (LowQualityModel) intent.getParcelableExtra("low_quality_types");
        videoPublishEditModel.dyliteParamsImpl = (DyLiteParams) intent.getParcelableExtra("extra_dylite_params");
    }

    public ARunnableS153S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
