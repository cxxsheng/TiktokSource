package X;

import Y.ACListenerS19S0200000_6;
import android.net.Uri;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Cec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239711Cec extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C2239721Ced> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public final void setData(List<C2239721Ced> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(fields);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1bc1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2239701Ceb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        List<String> urlList;
        String str;
        List<String> urlList2;
        String strRelease;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C2239701Ceb) {
            C2239721Ced data = (C2239721Ced) ((ArrayList) this.a).get(i);
            C2239701Ceb c2239701Ceb = (C2239701Ceb) holder;
            c2239701Ceb.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            TextView textView = c2239701Ceb.a;
            if (textView != null) {
                data.getClass();
                AhaUtil.Companion.getClass();
                int i2 = (int) data.LJ;
                if (i2 > 1073741824) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i2 / 1073741824);
                    sb.append("GB");
                    strRelease = StringBuilderCache.release(sb);
                } else if (i2 > 1048576) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i2 / 1048576);
                    sb2.append("MB");
                    strRelease = StringBuilderCache.release(sb2);
                } else if (i2 > 1024) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(i2 / 1024);
                    sb3.append("KB");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(i2);
                    sb4.append('B');
                    strRelease = StringBuilderCache.release(sb4);
                }
                textView.setText(Html.fromHtml(C2239721Ced.LIZ("width:") + "  " + data.LIZIZ + "  <br />" + C2239721Ced.LIZ("height:") + "  " + data.LIZJ + " <br />" + C2239721Ced.LIZ("sKey:") + "  " + data.LIZLLL + " <br />" + C2239721Ced.LIZ("fileSize:") + "  " + strRelease + " <br />" + C2239721Ced.LIZ("format:") + "  " + data.LJFF + " <br />" + C2239721Ced.LIZ("exif:") + "<br />     " + data.LJI + " <br />" + C2239721Ced.LIZ("sizeTag:") + "  " + data.LJIIIZ + " <br />" + C2239721Ced.LIZ("hasAlpha:") + "  " + data.LJIIIIZZ + " <br />" + C2239721Ced.LIZ("localPath:") + "  " + data.LJII + " <br />"));
            }
            TextView textView2 = c2239701Ceb.a;
            if (textView2 != null) {
                textView2.setTextIsSelectable(true);
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(c2239701Ceb.b);
            frescoLoadParams.setCallerId("cause_PicMockVewHolder");
            UrlModel urlModel = data.LIZ;
            if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && (StringsKt__StringsJVMKt.startsWith$default(str, "/storage/emulated", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "/data/user", false, 2, null))) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("file://");
                sb5.append(str);
                String string = Uri.parse(StringBuilderCache.release(sb5)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                UrlModel urlModel2 = data.LIZ;
                if (urlModel2 != null && (urlList2 = urlModel2.getUrlList()) != null) {
                    urlList2.clear();
                    urlList2.add(string);
                }
            }
            frescoLoadParams.setUrlModel(data.LIZ);
            frescoLoadParams.setAutoPlayAnimations(true);
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            Button button = c2239701Ceb.c;
            if (button != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS19S0200000_6(c2239701Ceb, data, 98));
            }
        }
    }
}
