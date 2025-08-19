package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog;

import X.C05F3;
import X.C0C70;
import X.C1621630sBy;
import X.C311330C2e;
import X.C312580C6z;
import X.InterfaceC312570C6y;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SelfDisciplineTargetDialog extends CommonBottomDialog {
    public static final C0C70 Companion = new Object() { // from class: X.0C70
    };
    public final InterfaceC312570C6y callback;
    public String selectedTarget;
    public final List<String> targetList;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39d6;
    }

    public final class TargetListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            List<String> list = SelfDisciplineTargetDialog.this.targetList;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public TargetListAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(SelfDisciplineTargetDialog.this.getContext()), R.layout.__res_0x7f0d3d32, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C312580C6z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            String str;
            boolean z;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            if (viewHolder instanceof C312580C6z) {
                TextView textView = ((C312580C6z) viewHolder).a;
                SelfDisciplineTargetDialog selfDisciplineTargetDialog = SelfDisciplineTargetDialog.this;
                List<String> list = selfDisciplineTargetDialog.targetList;
                if (list != null) {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i);
                } else {
                    str = null;
                }
                textView.setText(str);
                if (textView.getText() != null && Intrinsics.areEqual(textView.getText().toString(), selfDisciplineTargetDialog.selectedTarget)) {
                    z = true;
                } else {
                    z = false;
                }
                textView.setSelected(z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS229S0300000_6(textView, selfDisciplineTargetDialog, this, 7)));
            }
        }
    }

    private final void init() throws Resources.NotFoundException {
        String string;
        View viewFindViewById = findViewById(R.id.tv_cancel);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 411)));
        }
        View viewFindViewById2 = findViewById(R.id.tv_confirm);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 412)));
        }
        TextView textView = (TextView) findViewById(R.id.tv_title);
        SelfDisciplineContext.i.getClass();
        if (Intrinsics.areEqual(C311330C2e.LJ(), C1621630sBy.LJJIII(R.string.__res_0x7f11aef6))) {
            string = getContext().getResources().getString(R.string.__res_0x7f11aef4);
        } else {
            string = getContext().getResources().getString(R.string.__res_0x7f11aef5);
        }
        textView.setText(string);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.wqw);
        if (recyclerView != null) {
            recyclerView.setAdapter(new TargetListAdapter());
        }
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.wqw);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new SSGridLayoutManager(getContext(), 3));
        }
        RecyclerView recyclerView3 = (RecyclerView) findViewById(R.id.wqw);
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        RecyclerView recyclerView4 = (RecyclerView) findViewById(R.id.wqw);
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sr
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    outRect.bottom = C1621630sBy.LIZJ(8.0f);
                    if ((parent.getChildAdapterPosition(view) + 1) % 3 != 0) {
                        outRect.right = C1621630sBy.LIZJ(8.0f);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfDisciplineTargetDialog(Context context, String str, List<String> list, InterfaceC312570C6y interfaceC312570C6y) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.targetList = list;
        this.callback = interfaceC312570C6y;
        this.selectedTarget = str;
    }
}
