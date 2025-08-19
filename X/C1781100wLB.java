package X;

import Y.ACListenerS1S2201000_35;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS34S0300000_35;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.Node;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.ProjectSettingFileManagerActivity;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.UriUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wLB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781100wLB extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static File e;
    public final int a;
    public final AppCompatActivity b;
    public final Function1<String, Boolean> c;
    public final List<Node> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.d.get(i).LIZLLL;
    }

    public final int LLLLLIL(Node node) {
        if (node.LIZIZ().isEmpty()) {
            return 0;
        }
        List<Node> listLIZIZ = node.LIZIZ();
        int size = listLIZIZ.size();
        this.d.removeAll(listLIZIZ);
        for (Node node2 : listLIZIZ) {
            boolean z = node2.LJFF;
            if (z) {
                node2.LJFF = !z;
                size += LLLLLIL(node2);
            }
        }
        return size;
    }

    public final void LLLLL(File file) {
        Intent intent = new Intent("android.intent.action.VIEW");
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(absolutePath));
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ProjectSettingFileManager_Adapter", "mimeType is", mimeTypeFromExtension);
        }
        Uri uri = UriUtil.getUri(this.b, intent, file, BdpAppInfoUtil.getInstance().getFileProvider());
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ProjectSettingFileManager_Adapter", "uri is", uri);
        }
        if (Intrinsics.areEqual(mimeTypeFromExtension, "application/json")) {
            mimeTypeFromExtension = "text/plain";
        }
        intent.setDataAndType(uri, mimeTypeFromExtension);
        intent.addFlags(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.b, intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2510, parent, false);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return new C1781120wLD(view);
        }
        View view2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2511, parent, false);
        Intrinsics.checkNotNullExpressionValue(view2, "view");
        return new C1781160wLH(view2);
    }

    public final boolean LLLLIL(Node node, int i) {
        Boolean boolValueOf;
        List<Node> listLIZIZ;
        boolean zRemove;
        Integer numValueOf;
        List<Node> listLIZIZ2;
        Integer numValueOf2 = null;
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in delete, node is ");
            sb.append(node.LIZJ());
            sb.append(", parent's child size is ");
            Node node2 = node.LIZJ;
            if (node2 != null && (listLIZIZ2 = node2.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(listLIZIZ2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d("ProjectSettingFileManager_Adapter", objArr);
        }
        Node node3 = node.LIZJ;
        if (node3 != null) {
            if (!node3.LIZIZ().isEmpty()) {
                zRemove = node3.LIZIZ().remove(node);
            } else {
                zRemove = false;
            }
            boolValueOf = Boolean.valueOf(zRemove);
        } else {
            boolValueOf = null;
        }
        IOUtils.delete(node.LIZ);
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr2 = new Object[1];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parent's child size is ");
            Node node4 = node.LIZJ;
            if (node4 != null && (listLIZIZ = node4.LIZIZ()) != null) {
                numValueOf2 = Integer.valueOf(listLIZIZ.size());
            }
            sb2.append(numValueOf2);
            objArr2[0] = StringBuilderCache.release(sb2);
            BdpLogger.d("ProjectSettingFileManager_Adapter", objArr2);
        }
        int iLLLLLIL = LLLLLIL(node) + 1;
        boolean zRemove2 = this.d.remove(node);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mNodeList.remove is ");
            sb3.append(zRemove2);
            BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb3));
        }
        notifyItemRangeRemoved(i, iLLLLLIL);
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || !zRemove2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        float f;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Node node = this.d.get(i);
        int i2 = node.LIZIZ;
        if (holder instanceof C1781120wLD) {
            final C1781120wLD c1781120wLD = (C1781120wLD) holder;
            c1781120wLD.c.setText(node.LIZJ());
            c1781120wLD.itemView.setPaddingRelative(this.a * i2, 0, 0, 0);
            ImageView imageView = c1781120wLD.b;
            if (node.LJFF) {
                f = 90.0f;
            } else {
                f = 0.0f;
            }
            imageView.setRotation(f);
            c1781120wLD.b.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1781120wLD.d, new ACListenerS34S0300000_35(this, c1781120wLD, node, 0));
            c1781120wLD.a = new MenuItem.OnMenuItemClickListener() { // from class: X.0wL7
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    int layoutPosition = c1781120wLD.getLayoutPosition();
                    Node node2 = this.d.get(layoutPosition);
                    switch (it.getItemId()) {
                        case 100:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("DirViewHolder, click info, layoutPos is ");
                                sb.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb));
                            }
                            this.LLLLLILLIL(node2, layoutPosition);
                            break;
                        case 101:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DirViewHolder, click delete, layoutPos is ");
                                sb2.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb2));
                            }
                            this.LLLLJI(node2, layoutPosition, "folder");
                            break;
                        case 102:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("DirViewHolder, click copy path, layoutPos is ");
                                sb3.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb3));
                            }
                            C1781280wLT.LIZIZ(node2, this.b);
                            break;
                        case 104:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("DirViewHolder, click save to, layoutPos is ");
                                sb4.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb4));
                            }
                            C1781100wLB c1781100wLB = this;
                            File file = node2.LIZ;
                            c1781100wLB.getClass();
                            C1781100wLB.e = file;
                            try {
                                AppCompatActivity activity = c1781100wLB.b;
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), 98);
                                break;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.deb.fil17.pro111", "safol2", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                BdpLogger.e("ProjectSettingFileManager_Adapter", "save folder error: ", e2.getMessage());
                                return true;
                            }
                    }
                    return true;
                }
            };
            c1781120wLD.d.setOnCreateContextMenuListener(c1781120wLD);
            return;
        }
        if (holder instanceof C1781160wLH) {
            final C1781160wLH c1781160wLH = (C1781160wLH) holder;
            c1781160wLH.b.setText(node.LIZJ());
            c1781160wLH.itemView.setPaddingRelative(this.a * (i2 + 1), 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1781160wLH.c, new ACListenerS33S0200000_20(node, this, 12));
            c1781160wLH.a = new MenuItem.OnMenuItemClickListener() { // from class: X.0wL9
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    int layoutPosition = c1781160wLH.getLayoutPosition();
                    Node node2 = this.d.get(layoutPosition);
                    switch (it.getItemId()) {
                        case 100:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("FileViewHolder, click info, layoutPos is ");
                                sb.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb));
                            }
                            this.LLLLLILLIL(node2, layoutPosition);
                            break;
                        case 101:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("FileViewHolder, click delete, layoutPos is ");
                                sb2.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb2));
                            }
                            this.LLLLJI(node2, layoutPosition, "file");
                            break;
                        case 102:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("FileViewHolder, click copy path, layoutPos is ");
                                sb3.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb3));
                            }
                            C1781280wLT.LIZIZ(node2, this.b);
                            break;
                        case 104:
                            if (DebugUtil.DEBUGLOG) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("FileViewHolder, click save to, layoutPos is ");
                                sb4.append(i);
                                BdpLogger.d("ProjectSettingFileManager_Adapter", StringBuilderCache.release(sb4));
                            }
                            C1781100wLB c1781100wLB = this;
                            File file = node.LIZ;
                            c1781100wLB.getClass();
                            C1781100wLB.e = file;
                            try {
                                C1781280wLT.LIZLLL(c1781100wLB.b, file);
                                break;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.deb.fil17.pro111", "safi", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                BdpLogger.e("ProjectSettingFileManager_Adapter", "save fail, ", e2.getMessage());
                                return true;
                            }
                    }
                    return true;
                }
            };
            c1781160wLH.c.setOnCreateContextMenuListener(c1781160wLH);
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void LLLLLILLIL(Node node, int i) {
        String strRelease;
        File file = node.LIZ;
        if (!file.exists()) {
            LLLLIL(node, i);
            C1781280wLT.LJFF(this.b, "file not exists");
            return;
        }
        String absolutePath = file.getAbsolutePath();
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(file.lastModified()));
        long jLIZ = C1781280wLT.LIZ(node.LIZ);
        double d = jLIZ;
        if (d > 1.073741824E9d) {
            StringBuilder sb = StringBuilderCache.get();
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d / 1.073741824E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
            sb.append(" GB");
            strRelease = StringBuilderCache.release(sb);
        } else if (d > 1048576.0d) {
            StringBuilder sb2 = StringBuilderCache.get();
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d / 1048576.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sb2.append(str3);
            sb2.append(" MB");
            strRelease = StringBuilderCache.release(sb2);
        } else if (d > 1024.0d) {
            StringBuilder sb3 = StringBuilderCache.get();
            String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            sb3.append(str4);
            sb3.append(" KB");
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(jLIZ);
            sb4.append(" B");
            strRelease = StringBuilderCache.release(sb4);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.b);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("information of ");
        sb5.append(file.getName());
        builder.setTitle(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("path: ");
        sb6.append(absolutePath);
        sb6.append("\n\nmodified date: ");
        sb6.append(str);
        sb6.append("\n\nsize: ");
        sb6.append(strRelease);
        builder.setMessage(StringBuilderCache.release(sb6));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
    }

    public final void LLLLJI(Node node, int i, String str) {
        String strLIZJ = node.LIZJ();
        AlertDialog.Builder builder = new AlertDialog.Builder(this.b);
        builder.setTitle("Delete");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("are you sure to delete ");
        sb.append(str);
        sb.append(" '");
        sb.append(strLIZJ);
        sb.append("'?");
        builder.setMessage(StringBuilderCache.release(sb));
        builder.setPositiveButton("Delete", new ACListenerS1S2201000_35(this, node, i, str, strLIZJ, 0));
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: X.0wLJ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
    }

    public C1781100wLB(List levelOneList, int i, ProjectSettingFileManagerActivity mContext, Function1 rootNodeFilterFunction) {
        Intrinsics.checkNotNullParameter(levelOneList, "levelOneList");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(rootNodeFilterFunction, "rootNodeFilterFunction");
        this.a = i;
        this.b = mContext;
        this.c = rootNodeFilterFunction;
        this.d = CollectionsKt___CollectionsKt.toMutableList((Collection) levelOneList);
    }
}
