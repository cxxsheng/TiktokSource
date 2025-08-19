package com.bytedance.android.gamecp.business.comment.edit;

import X.C0WW7;
import X.C1615720s2R;
import X.C826900WPd;
import X.C828200WUd;
import X.C835770Wjk;
import Y.ACListenerS28S0200000_15;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorImageAdapter;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.android.gamecp.business.imagechoose.ImageChooseDialog;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentEditorImageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final CommentEditViewModel b;
    public final int c;
    public final int d;
    public final double e;
    public Integer f;
    public View g;
    public final LinkedList<C828200WUd> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    public final void LLLLIL() {
        if (this.h.size() < this.c) {
            if (this.h.size() == 0 || this.h.getLast().d != 0) {
                C828200WUd c828200WUd = new C828200WUd(-1L);
                c828200WUd.d = 0;
                this.h.add(c828200WUd);
            }
        }
    }

    public final void LLLLL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            int i = layoutParams.width;
            int i2 = this.d;
            if (i != i2) {
                layoutParams.width = i2;
            }
            int i3 = layoutParams.height;
            double d = this.e;
            if (i3 != ((int) (i2 * d))) {
                layoutParams.height = (int) (i2 * d);
            }
        }
    }

    public final void LLLLJI(ArrayList<C828200WUd> originalList) {
        CommentEditViewModel commentEditViewModel = this.b;
        if (commentEditViewModel != null) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(originalList, "originalList");
            ArrayList arrayList = new ArrayList();
            Iterator<C828200WUd> it = originalList.iterator();
            while (it.hasNext()) {
                C828200WUd next = it.next();
                String str = next.f;
                if (str != null && str.length() != 0) {
                    arrayList.add(next);
                }
            }
            System.currentTimeMillis();
            CommentImgUploadCenter commentImgUploadCenter = (CommentImgUploadCenter) commentEditViewModel.c.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str2 = ((C828200WUd) it2.next()).f;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            commentImgUploadCenter.LIZ(context, arrayList2, false, new ALambdaS493S0200000_20(commentEditViewModel, (CommentEditViewModel) arrayList, (List<? extends C828200WUd>) 0));
        }
    }

    public final void LLLLLIL(final Context context) {
        int size;
        ArrayList<C828200WUd> arrayListZk1;
        if (GameCpTargetUtils.isXg()) {
            HostProxy.getHostService().getHostAppService().checkUploadPlugin(context, true, new IPluginInstallCallback() { // from class: com.bytedance.android.gamecp.business.comment.edit.CommentEditorImageAdapter$showDialog$1
                @Override // com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback
                public final void onResult(boolean z) {
                    int size2;
                    ArrayList<C828200WUd> arrayListZk12;
                    if (z) {
                        Context context2 = context;
                        CommentEditorImageAdapter commentEditorImageAdapter = this;
                        int i = commentEditorImageAdapter.c;
                        CommentEditViewModel commentEditViewModel = commentEditorImageAdapter.b;
                        if (commentEditViewModel != null && (arrayListZk12 = commentEditViewModel.Zk1()) != null) {
                            size2 = arrayListZk12.size();
                        } else {
                            size2 = 0;
                        }
                        boolean zLIZ = C835770Wjk.LIZ();
                        CommentEditorImageAdapter commentEditorImageAdapter2 = this;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ImageChooseDialog(context2, i - size2, null, zLIZ, true, commentEditorImageAdapter2.f, new ALambdaS904S0100000_20(commentEditorImageAdapter2, 9), null));
                    }
                }
            });
            return;
        }
        int i = this.c;
        CommentEditViewModel commentEditViewModel = this.b;
        if (commentEditViewModel != null && (arrayListZk1 = commentEditViewModel.Zk1()) != null) {
            size = arrayListZk1.size();
        } else {
            size = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ImageChooseDialog(context, i - size, null, C835770Wjk.LIZ(), true, this.f, new ALambdaS904S0100000_20(this, 10), null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C0WW7 c0ww7 = (C0WW7) holder;
        LLLLL(c0ww7.a);
        LLLLL(c0ww7.f);
        C828200WUd c828200WUd = this.h.get(i);
        Intrinsics.checkNotNullExpressionValue(c828200WUd, "get(...)");
        C828200WUd c828200WUd2 = c828200WUd;
        if (c828200WUd2.d == 0) {
            int size = this.h.size() - 1;
            if (size > 0) {
                TextView textView = c0ww7.e;
                if (textView != null) {
                    textView.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f119837, Integer.valueOf(size), Integer.valueOf(this.c)));
                }
            } else {
                TextView textView2 = c0ww7.e;
                if (textView2 != null) {
                    textView2.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119832));
                }
            }
            HSImageView hSImageView = c0ww7.a;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            View view = c0ww7.b;
            if (view != null) {
                view.setVisibility(8);
            }
            ImageView imageView = c0ww7.d;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TextView textView3 = c0ww7.e;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            ImageView imageView2 = c0ww7.f;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0ww7.itemView, new ACListenerS49S0100000_12(this, 0));
        } else {
            String str = c828200WUd2.f;
            if (!TextUtils.equals(c0ww7.c, str)) {
                c0ww7.c = str;
                HSImageView hSImageView2 = c0ww7.a;
                int i2 = this.d / 2;
                C1615720s2R.LIZJ(hSImageView2, str, i2, i2, 8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0ww7.itemView, new View.OnClickListener() { // from class: X.0PRg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC649090PRg.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC649090PRg viewOnClickListenerC649090PRg, View view2) {
                    String simpleName;
                    viewOnClickListenerC649090PRg.getClass();
                    Context context = c0ww7.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    CommentEditorImageAdapter commentEditorImageAdapter = this;
                    commentEditorImageAdapter.getClass();
                    ArrayList arrayList = new ArrayList();
                    Iterator<C828200WUd> it = commentEditorImageAdapter.h.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C828200WUd next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        C828200WUd c828200WUd3 = next;
                        if (c828200WUd3.f != null) {
                            arrayList.add(new PVMediaModel("file://" + c828200WUd3.f, 1));
                        }
                    }
                    C830940Wbx.LIZ(context, arrayList, i, c0ww7.itemView, null, null, 208);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC649090PRg.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.CommentEditorImageAdapter$onBindViewHolder$2", "com_bytedance_android_gamecp_business_comment_edit_CommentEditorImageAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ImageView imageView3 = c0ww7.d;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            TextView textView4 = c0ww7.e;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            View view2 = c0ww7.b;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            HSImageView hSImageView3 = c0ww7.a;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(0);
            }
            ImageView imageView4 = c0ww7.f;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
        }
        View view3 = c0ww7.b;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS28S0200000_15(this, c828200WUd2, 0));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1402, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = this.g;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view = null;
        }
        C0WW7 c0ww7 = new C0WW7(view);
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view3 = null;
        }
        c0ww7.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qo2);
        View view4 = this.g;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view4 = null;
        }
        c0ww7.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.mou);
        View view5 = this.g;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view5 = null;
        }
        c0ww7.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.kpy);
        View view6 = this.g;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            view6 = null;
        }
        c0ww7.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._292_res_0x7f0abdba);
        View view7 = this.g;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
        } else {
            view2 = view7;
        }
        c0ww7.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jdt);
        return c0ww7;
    }

    public CommentEditorImageAdapter(Context mContext, CommentEditViewModel commentEditViewModel, int i) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = commentEditViewModel;
        this.c = 6;
        this.d = i;
        this.e = 1.0d;
        this.h = new LinkedList<>();
    }
}
