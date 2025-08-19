package com.bytedance.android.livesdk.admin;

import X.C1261570ipE;
import X.C1363905Fi;
import X.C1364105Fk;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes23.dex */
public class BottomMenuDialog extends Dialog {
    public C1363905Fi mAdapter;
    public Context mContext;
    public RecyclerView mListView;

    public void com_bytedance_android_livesdk_admin_BottomMenuDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_admin_BottomMenuDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_admin_BottomMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_admin_BottomMenuDialog__onStop$___twin___() {
        super.onStop();
    }

    public int getLayout() {
        return R.layout.__res_0x7f0d3941;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_admin_BottomMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_admin_BottomMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_admin_BottomMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public RecyclerView.ItemDecoration getItemDecoration() {
        final Context context = this.mContext;
        return new RecyclerView.ItemDecoration(context) { // from class: X.05RN
            public static final int[] e = {android.R.attr.listDivider};
            public final Drawable a;
            public int b;
            public final boolean c;
            public final boolean d;

            {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e);
                this.a = context.getResources().getDrawable(R.drawable.__res_0x7f086e72);
                typedArrayObtainStyledAttributes.recycle();
                this.b = 1;
                this.c = false;
                this.d = true;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                if (this.b == 1) {
                    int paddingLeft = recyclerView.getPaddingLeft();
                    int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                    int childCount = recyclerView.getChildCount();
                    if (!this.d) {
                        childCount--;
                    }
                    for (int i = 0; i < childCount; i++) {
                        View childAt = recyclerView.getChildAt(i);
                        this.a.setBounds(paddingLeft, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin, width, (this.a.getIntrinsicHeight() + r2) - 1);
                        this.a.draw(canvas);
                    }
                    if (this.c) {
                        View childAt2 = recyclerView.getChildAt(0);
                        if (recyclerView.getChildPosition(childAt2) == 0) {
                            int top = childAt2.getTop() - ((ViewGroup.MarginLayoutParams) childAt2.getLayoutParams()).topMargin;
                            this.a.setBounds(paddingLeft, (top - this.a.getIntrinsicHeight()) + 1, width, top);
                            this.a.draw(canvas);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int paddingTop = recyclerView.getPaddingTop();
                int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                int childCount2 = recyclerView.getChildCount();
                if (!this.d) {
                    childCount2--;
                }
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt3 = recyclerView.getChildAt(i2);
                    int right = childAt3.getRight() + ((ViewGroup.MarginLayoutParams) childAt3.getLayoutParams()).rightMargin;
                    this.a.setBounds(right, paddingTop, this.a.getIntrinsicHeight() + right, height);
                    this.a.draw(canvas);
                }
                if (this.c) {
                    View childAt4 = recyclerView.getChildAt(0);
                    if (recyclerView.getChildPosition(childAt4) == 0) {
                        this.a.setBounds(childAt4.getLeft() - ((ViewGroup.MarginLayoutParams) childAt4.getLayoutParams()).leftMargin, paddingTop, this.a.getIntrinsicHeight() + paddingTop, height);
                        this.a.draw(canvas);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int iDip2Px;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (this.c && childAdapterPosition == 0) {
                    iDip2Px = this.a.getIntrinsicHeight();
                } else {
                    iDip2Px = 0;
                }
                if (this.b == 1) {
                    if (childAdapterPosition == 0) {
                        iDip2Px += (int) UIUtils.dip2Px(recyclerView.getContext(), 0);
                    }
                    rect.set(0, iDip2Px, 0, this.a.getIntrinsicHeight());
                    return;
                }
                rect.set(0, iDip2Px, this.a.getIntrinsicWidth(), 0);
            }
        };
    }

    public BottomMenuDialog(Context context) {
        super(context, R.style.__res_0x7f120bab);
        this.mContext = context;
        this.mAdapter = new C1363905Fi(context);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_admin_BottomMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_admin_BottomMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BottomMenuDialog bottomMenuDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bottomMenuDialog, false);
        }
        bottomMenuDialog.com_bytedance_android_livesdk_admin_BottomMenuDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_admin_BottomMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BottomMenuDialog bottomMenuDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bottomMenuDialog, true);
        }
        bottomMenuDialog.com_bytedance_android_livesdk_admin_BottomMenuDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_admin_BottomMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BottomMenuDialog bottomMenuDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bottomMenuDialog, false);
        }
        bottomMenuDialog.com_bytedance_android_livesdk_admin_BottomMenuDialog__onStop$___twin___();
    }

    public void setData(List<C1364105Fk> list) {
        C1363905Fi c1363905Fi = this.mAdapter;
        if (c1363905Fi != null) {
            ((ArrayList) c1363905Fi.b).clear();
            ((ArrayList) c1363905Fi.b).addAll(list);
            c1363905Fi.notifyDataSetChanged();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = View.inflate(getContext(), getLayout(), null);
        viewInflate.setMinimumWidth(10000);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.x = 0;
        attributes.y = -1000;
        attributes.gravity = 80;
        onWindowAttributesChanged(attributes);
        setCanceledOnTouchOutside(true);
        setContentView(viewInflate);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.qrt);
        this.mListView = recyclerView;
        recyclerView.setLayoutManager(new SSLinearLayoutManager(this.mContext, 1));
        this.mListView.addItemDecoration(getItemDecoration());
        this.mListView.setAdapter(this.mAdapter);
    }
}
