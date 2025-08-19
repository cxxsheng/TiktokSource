package com.bytedance.android.live.room.discovery;

import X.InterfaceC1461790o2A;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AnchorPerfMonitorDialogDetail extends CommonBottomDialog {
    public ArrayAdapter<CharSequence> adapter;
    public final List<CharSequence> records;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3912;
    }

    public final ArrayAdapter<CharSequence> getAdapter() {
        return this.adapter;
    }

    public final List<CharSequence> getRecords() {
        return this.records;
    }

    private final void initDialogUI() {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS833S0100000_2(this, 65));
    }

    public final void setAdapter(ArrayAdapter<CharSequence> arrayAdapter) {
        this.adapter = arrayAdapter;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.05AQ
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        initDialogUI();
        View viewFindViewById = findViewById(R.id.anp);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 492));
        }
        this.adapter = new ArrayAdapter<>(getContext(), R.layout.__res_0x7f0d37a1, this.records);
        ListView listView = (ListView) findViewById(R.id.list);
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.adapter);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnchorPerfMonitorDialogDetail(Context context, List<? extends CharSequence> records) {
        super(context, true, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(records, "records");
        this.records = records;
    }
}
