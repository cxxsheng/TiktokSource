package X;

import O.O;
import Y.ACListenerS47S0200000_35;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.util.ClipboardManagerUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780660wKT extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final List<C1780650wKS> b;
    public final int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C1780650wKS) ((ArrayList) this.b).get(i)).LJ;
    }

    public C1780660wKT(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ArrayList();
        this.c = (int) context.getResources().getDimension(R.dimen.__res_0x7f070211);
    }

    public final void setData(List<C1780690wKW> jsonDataList) {
        Intrinsics.checkNotNullParameter(jsonDataList, "jsonDataList");
        ((ArrayList) this.b).clear();
        Iterator it = ((ArrayList) jsonDataList).iterator();
        while (it.hasNext()) {
            C1780690wKW c1780690wKW = (C1780690wKW) it.next();
            List<C1780650wKS> list = this.b;
            ArrayList arrayList = (ArrayList) list;
            arrayList.add(new C1780650wKS(0, c1780690wKW.LIZIZ, c1780690wKW.LIZ));
        }
        notifyDataSetChanged();
    }

    public final int LLLLIL(C1780650wKS c1780650wKS) {
        if (((ArrayList) c1780650wKS.LJFF).isEmpty()) {
            return 0;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1780650wKS.LIZ);
            sb.append(" removing child");
            BdpLogger.d("ShowSettings", StringBuilderCache.release(sb));
        }
        ArrayList arrayList = (ArrayList) c1780650wKS.LJFF;
        int size = arrayList.size();
        ((ArrayList) this.b).removeAll(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1780650wKS c1780650wKS2 = (C1780650wKS) it.next();
            boolean z = c1780650wKS2.LIZLLL;
            if (z) {
                c1780650wKS2.LIZLLL = !z;
                size += LLLLIL(c1780650wKS2);
            }
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2514, parent, false);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return new ViewOnCreateContextMenuListenerC1780670wKU(view);
        }
        View view2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2515, parent, false);
        Intrinsics.checkNotNullExpressionValue(view2, "view");
        return new C1780680wKV(view2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        float f;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1780650wKS c1780650wKS = (C1780650wKS) ((ArrayList) this.b).get(i);
        if (holder instanceof ViewOnCreateContextMenuListenerC1780670wKU) {
            final ViewOnCreateContextMenuListenerC1780670wKU viewOnCreateContextMenuListenerC1780670wKU = (ViewOnCreateContextMenuListenerC1780670wKU) holder;
            viewOnCreateContextMenuListenerC1780670wKU.b.setText(c1780650wKS.LIZ);
            ImageView imageView = viewOnCreateContextMenuListenerC1780670wKU.a;
            if (c1780650wKS.LIZLLL) {
                f = 90.0f;
            } else {
                f = 0.0f;
            }
            imageView.setRotation(f);
            viewOnCreateContextMenuListenerC1780670wKU.itemView.setPaddingRelative(c1780650wKS.LIZJ * this.c, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewOnCreateContextMenuListenerC1780670wKU.c, new ACListenerS47S0200000_35(this, viewOnCreateContextMenuListenerC1780670wKU, 0));
            viewOnCreateContextMenuListenerC1780670wKU.d = new MenuItem.OnMenuItemClickListener() { // from class: X.0wKY
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) throws JSONException {
                    Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                    C1780650wKS c1780650wKS2 = (C1780650wKS) ((ArrayList) this.LIZ.b).get(viewOnCreateContextMenuListenerC1780670wKU.getLayoutPosition());
                    Object obj = c1780650wKS2.LIZIZ;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jsonObj = (JSONObject) obj;
                    final String jsonKey = c1780650wKS2.LIZ;
                    int itemId = menuItem.getItemId();
                    if (itemId != 100) {
                        if (itemId == 101) {
                            final Context context = this.LIZ.a;
                            Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
                            Intrinsics.checkNotNullParameter(jsonKey, "jsonKey");
                            Intrinsics.checkNotNullParameter(context, "context");
                            AlertDialog.Builder builder = new AlertDialog.Builder(context);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("JSON string of: ");
                            sb.append(jsonKey);
                            builder.setTitle(StringBuilderCache.release(sb));
                            final String string = jsonObj.toString(4);
                            builder.setMessage(string);
                            builder.setNegativeButton("ok", new DialogInterface.OnClickListener() { // from class: X.0wKa
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                }
                            });
                            builder.setNeutralButton("copy", new DialogInterface.OnClickListener() { // from class: X.0wKZ
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    try {
                                        ClipboardManagerUtil.set(O.C("\"", jsonKey, "\": ", string), context);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), "Copied json to clipboard", 0));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.set1.ShowSettingsHelperKt$showFormatJson$1$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                                        if (DebugUtil.DEBUGLOG) {
                                            BdpLogger.d("ShowSettings", "copy error", e);
                                        }
                                    }
                                }
                            });
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
                        }
                    } else {
                        Context context2 = this.LIZ.a;
                        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
                        Intrinsics.checkNotNullParameter(jsonKey, "jsonKey");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        try {
                            ClipboardManagerUtil.set("\"" + jsonKey + "\":" + jsonObj, context2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2.getApplicationContext(), "Copied to clipboard", 0));
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.set1.sho115", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("ShowSettings", "copy error", e);
                                return true;
                            }
                        }
                    }
                    return true;
                }
            };
            viewOnCreateContextMenuListenerC1780670wKU.c.setOnCreateContextMenuListener(viewOnCreateContextMenuListenerC1780670wKU);
            return;
        }
        if (!(holder instanceof C1780680wKV)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1780650wKS.LIZ);
        sb.append(": ");
        sb.append(c1780650wKS.LIZIZ);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, c1780650wKS.LIZ.length() + 1, 17);
        ((C1780680wKV) holder).a.setText(spannableStringBuilder);
        holder.itemView.setPaddingRelative((c1780650wKS.LIZJ + 1) * this.c, 0, 0, 0);
    }
}
