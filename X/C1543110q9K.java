package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543110q9K {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZIZ(final C1543060q9F c1543060q9F) {
        Intrinsics.checkNotNullParameter(c1543060q9F, "<this>");
        String str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) c1543060q9F.LJIJI);
        if (str == null) {
            str = "init";
        }
        switch (str.hashCode()) {
            case -1867169789:
                if (str.equals("success")) {
                    new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9U
                        @Override // X.AbstractC1516890pT2
                        public final String LIZ() {
                            return "ad_hybrid_load_finish";
                        }

                        @Override // X.AbstractC1516890pT2
                        public final void LIZIZ() {
                            C1543060q9F c1543060q9F2 = this.LIZ;
                            if (c1543060q9F2.LJIIJ) {
                                return;
                            }
                            c1543060q9F2.LJIIJ = true;
                            super.LIZIZ();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1543060q9F);
                            Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case -1281977283:
                if (str.equals("failed")) {
                    new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9U
                        @Override // X.AbstractC1516890pT2
                        public final String LIZ() {
                            return "ad_hybrid_load_finish";
                        }

                        @Override // X.AbstractC1516890pT2
                        public final void LIZIZ() {
                            C1543060q9F c1543060q9F2 = this.LIZ;
                            if (c1543060q9F2.LJIIJ) {
                                return;
                            }
                            c1543060q9F2.LJIIJ = true;
                            super.LIZIZ();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1543060q9F);
                            Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case -884730095:
                if (str.equals("real_init") && !c1543060q9F.LJI) {
                    new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9W
                        @Override // X.AbstractC1516890pT2
                        public final String LIZ() {
                            return "ad_hybrid_load_init";
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1543060q9F);
                            Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case 3237136:
                if (str.equals("init") && c1543060q9F.LJI) {
                    new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9W
                        @Override // X.AbstractC1516890pT2
                        public final String LIZ() {
                            return "ad_hybrid_load_init";
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1543060q9F);
                            Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                        }
                    }.LIZIZ();
                    break;
                }
                break;
            case 1090594823:
                if (str.equals(BuildConfig.BUILD_TYPE)) {
                    if (c1543060q9F.LJI || ((ArrayList) c1543060q9F.LJIJI).contains("real_init")) {
                        new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9U
                            @Override // X.AbstractC1516890pT2
                            public final String LIZ() {
                                return "ad_hybrid_load_finish";
                            }

                            @Override // X.AbstractC1516890pT2
                            public final void LIZIZ() {
                                C1543060q9F c1543060q9F2 = this.LIZ;
                                if (c1543060q9F2.LJIIJ) {
                                    return;
                                }
                                c1543060q9F2.LJIIJ = true;
                                super.LIZIZ();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1543060q9F);
                                Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                            }
                        }.LIZIZ();
                        new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9M
                            @Override // X.AbstractC1516890pT2
                            public final String LIZ() {
                                return "ad_hybrid_load_duration";
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                String str2;
                                super(c1543060q9F);
                                Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                                if (c1543060q9F.LJI) {
                                    str2 = "init";
                                } else {
                                    str2 = "real_init";
                                }
                                long jLIZLLL = c1543060q9F.LIZLLL("start", "resolved", false);
                                if (jLIZLLL > 0 && jLIZLLL <= 100000) {
                                    put("params_resolve_duration", jLIZLLL);
                                }
                                long jLIZLLL2 = c1543060q9F.LIZLLL("start", "created", false);
                                if (jLIZLLL2 > 0 && jLIZLLL2 <= 100000) {
                                    put("instance_created_duration", jLIZLLL2);
                                }
                                long jLIZLLL3 = c1543060q9F.LIZLLL(str2, "success", false);
                                if (jLIZLLL3 > 0 && jLIZLLL3 <= 100000) {
                                    put("load_success_duration", jLIZLLL3);
                                }
                                long jLIZLLL4 = c1543060q9F.LIZLLL(str2, "failed", false);
                                if (jLIZLLL4 > 0 && jLIZLLL4 <= 100000) {
                                    put("load_fail_duration", jLIZLLL4);
                                }
                                long jLIZLLL5 = c1543060q9F.LIZLLL(str2, "webstart", false);
                                if (jLIZLLL5 > 0 && jLIZLLL5 <= 100000) {
                                    put("web_page_start_duration", jLIZLLL5);
                                }
                                long jLIZLLL6 = c1543060q9F.LIZLLL("webstart", "webfinish", false);
                                if (jLIZLLL6 > 0 && jLIZLLL6 <= 100000) {
                                    put("real_web_load_duration", jLIZLLL6);
                                }
                                long jLIZLLL7 = c1543060q9F.LIZLLL(str2, "lynxstart", false);
                                if (jLIZLLL7 > 0 && jLIZLLL7 <= 100000) {
                                    put("lynx_load_start_duration", jLIZLLL7);
                                }
                                long jLIZLLL8 = c1543060q9F.LIZLLL(str2, "lynxfinish", false);
                                if (jLIZLLL8 > 0 && jLIZLLL8 <= 100000) {
                                    put("lynx_first_screen_duration", jLIZLLL8);
                                }
                                long jLIZLLL9 = c1543060q9F.LIZLLL("lynxstart", "lynxfinish", false);
                                if (jLIZLLL9 > 0 && jLIZLLL9 <= 100000) {
                                    put("real_lynx_load_duration", jLIZLLL9);
                                }
                                JSONObject jSONObject = c1543060q9F.LJIIIZ;
                                if (jSONObject != null) {
                                    long jOptLong = jSONObject.optLong("first_page_layout", -1L);
                                    if (jOptLong > 0 && jOptLong <= 100000) {
                                        put("lynx_pref_layout_duration", jOptLong);
                                    }
                                }
                                long jLIZLLL10 = c1543060q9F.LIZLLL(str2, BuildConfig.BUILD_TYPE, false);
                                if (jLIZLLL10 > 0 && jLIZLLL10 <= 100000) {
                                    put("init_release_duration", jLIZLLL10);
                                }
                                if (Intrinsics.areEqual(c1543060q9F.LIZLLL, "activity")) {
                                    long jLIZLLL11 = c1543060q9F.LIZLLL(str2, "start", false);
                                    if (jLIZLLL11 > 0 && jLIZLLL11 <= 100000) {
                                        put("activity_launch_duration", jLIZLLL11);
                                    }
                                }
                            }
                        }.LIZIZ();
                        new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9C
                            @Override // X.AbstractC1516890pT2
                            public final String LIZ() {
                                return "ad_hybrid_exception";
                            }

                            @Override // X.AbstractC1516890pT2
                            public final void LIZIZ() {
                                super.LIZIZ();
                                C1543060q9F c1543060q9F2 = this.LIZ;
                                ((ArrayList) c1543060q9F2.LJIIJJI).clear();
                                ((ArrayList) c1543060q9F2.LJIIL).clear();
                                ((ArrayList) c1543060q9F2.LJIILIIL).clear();
                                ((ArrayList) c1543060q9F2.LJIILJJIL).clear();
                                ((ArrayList) c1543060q9F2.LJIILL).clear();
                                ((ArrayList) c1543060q9F2.LJIILLIIL).clear();
                                ((ArrayList) c1543060q9F2.LJIIZILJ).clear();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                int i;
                                int i2;
                                int i3;
                                super(c1543060q9F);
                                Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                                long jLJ = c1543060q9F.LJ("failed", false);
                                if (jLJ > 0) {
                                    if (c1543060q9F.LJ("created", false) > 0) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    put("is_instance_created", i);
                                    long jLJ2 = c1543060q9F.LJ("webstart", false);
                                    if (0 <= jLJ2 && jLJ2 <= jLJ) {
                                        i2 = 1;
                                    } else {
                                        i2 = 0;
                                    }
                                    put("is_web_started", i2);
                                    long jLJ3 = c1543060q9F.LJ("lynxstart", false);
                                    if (0 <= jLJ3 && jLJ3 <= jLJ) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    put("is_lynx_started", i3);
                                }
                                Throwable th = c1543060q9F.LJIIIIZZ;
                                String message = th != null ? th.getMessage() : null;
                                if (message != null && message.length() != 0) {
                                    if (message.length() < 100) {
                                        put("load_fail_msg", message);
                                    } else {
                                        Object objSubstring = message.substring(0, 100);
                                        Intrinsics.checkNotNullExpressionValue(objSubstring, "substring(...)");
                                        put("load_fail_msg", objSubstring);
                                    }
                                }
                                int i4 = c1543060q9F.LJIJ;
                                if (i4 > 0 && i4 <= 100000) {
                                    put("web_render_process_gone_times", i4);
                                }
                                List<Integer> list = c1543060q9F.LJIILIIL;
                                if (!list.isEmpty()) {
                                    put("web_received_error_code", list.get(0).intValue());
                                }
                                List<Integer> list2 = c1543060q9F.LJIILL;
                                if (!list2.isEmpty()) {
                                    put("web_http_error_code", list2.get(0).intValue());
                                }
                                List<Integer> list3 = c1543060q9F.LJIIZILJ;
                                if (!list3.isEmpty()) {
                                    put("web_ssl_error_code", list3.get(0).intValue());
                                }
                                List<Integer> list4 = c1543060q9F.LJIIJJI;
                                if (!list4.isEmpty()) {
                                    put("lynx_error_code", list4.get(0).intValue());
                                }
                                HashMap map = new HashMap();
                                put("web_received_error_count", ((ArrayList) c1543060q9F.LJIILIIL).size());
                                put("web_ssl_error_count", ((ArrayList) c1543060q9F.LJIIZILJ).size());
                                put("web_http_error_count", ((ArrayList) c1543060q9F.LJIILL).size());
                                put("lynx_error_count", ((ArrayList) c1543060q9F.LJIIJJI).size());
                                List<String> list5 = c1543060q9F.LJIIL;
                                StringBuilder sb = new StringBuilder();
                                Iterator<String> it = list5.iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next());
                                    sb.append(" , ");
                                }
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                if (string.length() > 1000) {
                                    String strSubstring = string.substring(0, 1000);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    map.put("lynx_err_msg", strSubstring);
                                } else {
                                    map.put("lynx_err_msg", string);
                                }
                                List<String> list6 = c1543060q9F.LJIILJJIL;
                                StringBuilder sb2 = new StringBuilder();
                                Iterator<String> it2 = list6.iterator();
                                while (it2.hasNext()) {
                                    sb2.append(it2.next());
                                    sb2.append(" , ");
                                }
                                String string2 = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                if (string2.length() > 1000) {
                                    String strSubstring2 = string2.substring(0, 1000);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    map.put("web_err_msg", strSubstring2);
                                } else {
                                    map.put("web_err_msg", string2);
                                }
                                put(MiPushMessage.KEY_EXTRA, map);
                            }
                        }.LIZIZ();
                        new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9H
                            @Override // X.AbstractC1516890pT2
                            public final String LIZ() {
                                return "ad_hybrid_load_resource";
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1543060q9F);
                                Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                                int size = ((ArrayList) c1543060q9F.LJJ).size();
                                if (size >= 0 && size <= 1000) {
                                    put("load_file_success", size);
                                }
                                int size2 = ((ArrayList) c1543060q9F.LJJI).size();
                                if (size2 >= 0 && size2 <= 1000) {
                                    put("load_file_fail", size2);
                                }
                                List<Uri> list = c1543060q9F.LJJI;
                                StringBuilder sb = new StringBuilder();
                                Iterator<Uri> it = list.iterator();
                                while (it.hasNext()) {
                                    sb.append(it.next().toString());
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                String string = sb.toString();
                                if (string != null && string.length() > 0) {
                                    if (string.length() > 1000) {
                                        put("load_file_fail_uri", string.subSequence(0, 1000));
                                    } else {
                                        put("load_file_fail_uri", string);
                                    }
                                }
                                int size3 = ((ArrayList) c1543060q9F.LJJIFFI).size();
                                if (size3 >= 0 && size3 <= 1000) {
                                    put("download_file_success", size3);
                                }
                                int size4 = ((ArrayList) c1543060q9F.LJJII).size();
                                if (size4 >= 0 && size4 <= 1000) {
                                    put("download_file_fail", size4);
                                }
                                List<Integer> list2 = c1543060q9F.LJJIII;
                                if (list2 != null && (!list2.isEmpty())) {
                                    put("download_file_fail_err_code", list2);
                                }
                            }
                        }.LIZIZ();
                        break;
                    }
                }
                break;
            case 1278009010:
                if (str.equals("pre_render")) {
                    new AbstractC1543050q9E(c1543060q9F) { // from class: X.0q9S
                        @Override // X.AbstractC1516890pT2
                        public final String LIZ() {
                            return "ad_pre_render";
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1543060q9F);
                            Intrinsics.checkNotNullParameter(c1543060q9F, "session");
                            put("pre_render_status", c1543060q9F.LJII);
                            put("pre_render_duration", 0L);
                        }
                    }.LIZIZ();
                    break;
                }
                break;
        }
    }

    public static void LIZ(RifleLoaderBuilder rifleLoaderBuilder, boolean z) {
        long j;
        C1543060q9F c1543060q9FLIZ;
        BaseUriLoadDelegate baseUriLoadDelegate;
        List listMutableListOf;
        List listMutableListOf2;
        List listMutableListOf3;
        Intrinsics.checkNotNullParameter(rifleLoaderBuilder, "<this>");
        final ContextProviderFactory contextProviderFactory = rifleLoaderBuilder.LJ;
        ILoadContainerStrategy iLoadContainerStrategy = rifleLoaderBuilder.LJJJI;
        String str = rifleLoaderBuilder.LJJJ;
        String str2 = rifleLoaderBuilder.LJJIIJZLJL;
        Bundle bundle = rifleLoaderBuilder.LIZ;
        if (bundle != null) {
            j = bundle.getLong("ad_id");
        } else {
            j = 0;
        }
        if (iLoadContainerStrategy instanceof ContainerActivityStrategy) {
            c1543060q9FLIZ = C1543180q9R.LIZ(j, str, z, str2, "activity", true);
        } else if (iLoadContainerStrategy instanceof ContainerFragmentStrategy) {
            c1543060q9FLIZ = C1543180q9R.LIZ(j, str, z, str2, "fragment", ((ContainerFragmentStrategy) iLoadContainerStrategy).needLoadAfterActivityCreated());
        } else if (iLoadContainerStrategy instanceof ContainerViewStrategy) {
            c1543060q9FLIZ = C1543180q9R.LIZ(j, str, z, str2, "view", true);
        } else {
            c1543060q9FLIZ = C1543180q9R.LIZ(j, str, z, str2, "view_stub", true);
        }
        contextProviderFactory.registerHolder(C1543060q9F.class, c1543060q9FLIZ);
        rifleLoaderBuilder.LJJIIJ = new InterfaceC1542580q8T() { // from class: X.0q9Q
            @Override // X.InterfaceC1542580q8T
            public final void LIZIZ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LIZLLL(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJFF(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJI(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJII(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIIIIZZ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIIJ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIIJJI(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIIL(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIILIIL(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIILJJIL(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIILL(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIIZILJ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIJI(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIJJ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
            }

            @Override // X.InterfaceC1542580q8T
            public final void LIZ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
                C1543060q9F c1543060q9F = (C1543060q9F) contextProviderFactory2.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZIZ("real_init");
                }
            }

            @Override // X.InterfaceC1542580q8T
            public final void LIZJ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
                C1543060q9F c1543060q9F = (C1543060q9F) contextProviderFactory2.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZ("activity_resume");
                }
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
                C1543060q9F c1543060q9F = (C1543060q9F) contextProviderFactory2.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZIZ(BuildConfig.BUILD_TYPE);
                }
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIIIZ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
                C1543060q9F c1543060q9F = (C1543060q9F) contextProviderFactory2.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZ("activity_create");
                }
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIILLIIL(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
                C1543060q9F c1543060q9F = (C1543060q9F) contextProviderFactory2.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZ("activity_pause");
                }
            }

            @Override // X.InterfaceC1542580q8T
            public final void LJIJ(ContextProviderFactory contextProviderFactory2) {
                Intrinsics.checkNotNullParameter(contextProviderFactory2, "contextProviderFactory");
                C1543060q9F c1543060q9F = (C1543060q9F) contextProviderFactory2.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZ("activity_destroy");
                }
            }
        };
        IBulletLifeCycle iBulletLifeCycle = rifleLoaderBuilder.LIZLLL;
        if (iBulletLifeCycle instanceof BaseUriLoadDelegate) {
            baseUriLoadDelegate = (BaseUriLoadDelegate) iBulletLifeCycle;
        } else {
            baseUriLoadDelegate = null;
        }
        BaseUriLoadDelegate baseUriLoadDelegate2 = new BaseUriLoadDelegate(contextProviderFactory) { // from class: X.0q9L
            public final ContextProviderFactory a;
            public IBulletContainer b;

            {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "providerFactory");
                this.a = contextProviderFactory;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LJIIIIZZ = e;
                    c1543060q9F.LIZIZ("failed");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZIZ("success");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                KitType kitType;
                Intrinsics.checkNotNullParameter(uri, "uri");
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    Intrinsics.checkNotNullExpressionValue(uri.toString(), "toString(...)");
                    if (iKitViewService == null || (kitType = iKitViewService.getKitType()) == null || C1170030gRa.LIZ[kitType.ordinal()] != 1) {
                    }
                    c1543060q9F.LIZIZ("created");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.b = iBulletContainer;
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    Intrinsics.checkNotNullExpressionValue(uri.toString(), "toString(...)");
                    c1543060q9F.LIZIZ("start");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                IBulletContainer iBulletContainer = this.b;
                if (iBulletContainer != null) {
                    iBulletContainer.extraSchemaModelOfType(C1544560qBf.class);
                }
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZIZ("resolved");
                }
            }
        };
        if (baseUriLoadDelegate instanceof C1329430kag) {
            listMutableListOf = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1329430kag) baseUriLoadDelegate).a);
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(baseUriLoadDelegate);
        }
        listMutableListOf.add(baseUriLoadDelegate2);
        rifleLoaderBuilder.uriLoadDelegate(new C1329430kag(listMutableListOf));
        BulletWebViewClient bulletWebViewClient = rifleLoaderBuilder.LJFF;
        BulletWebViewClient bulletWebViewClient2 = new BulletWebViewClient(contextProviderFactory) { // from class: X.0q9D
            public final ContextProviderFactory b;

            {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "providerFactory");
                this.b = contextProviderFactory;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str3) {
                C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZIZ("webfinish");
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LJIJ++;
                }
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                if (sslError != null) {
                    int primaryError = sslError.getPrimaryError();
                    C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                    if (c1543060q9F != null) {
                        ((ArrayList) c1543060q9F.LJIIZILJ).add(Integer.valueOf(primaryError));
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str3, Bitmap bitmap) {
                long j2;
                C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    j2 = c1543060q9F.LIZIZ;
                } else {
                    j2 = 0;
                }
                C2018507oi.LIZIZ(j2, Long.valueOf(System.currentTimeMillis()), "open_time");
                C1543060q9F c1543060q9F2 = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                if (c1543060q9F2 != null) {
                    c1543060q9F2.LIZIZ("webstart");
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceResponse != null) {
                    int statusCode = webResourceResponse.getStatusCode();
                    C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                    if (c1543060q9F != null) {
                        ((ArrayList) c1543060q9F.LJIILL).add(Integer.valueOf(statusCode));
                        List<String> list = c1543060q9F.LJIILLIIL;
                        String reasonPhrase = webResourceResponse.getReasonPhrase();
                        if (reasonPhrase == null) {
                            reasonPhrase = "";
                        }
                        ((ArrayList) list).add(reasonPhrase);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                int errorCode;
                String string;
                CharSequence description;
                C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    List<Integer> list = c1543060q9F.LJIILIIL;
                    if (webResourceError != null) {
                        errorCode = webResourceError.getErrorCode();
                    } else {
                        errorCode = -1;
                    }
                    ((ArrayList) list).add(Integer.valueOf(errorCode));
                    List<String> list2 = c1543060q9F.LJIILJJIL;
                    if (webResourceError == null || (description = webResourceError.getDescription()) == null || (string = description.toString()) == null) {
                        string = "";
                    }
                    ((ArrayList) list2).add(string);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str3, String str4) {
                C1543060q9F c1543060q9F = (C1543060q9F) this.b.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    ((ArrayList) c1543060q9F.LJIILIIL).add(Integer.valueOf(i));
                    List<String> list = c1543060q9F.LJIILJJIL;
                    if (str3 == null) {
                        str3 = "";
                    }
                    ((ArrayList) list).add(str3);
                }
            }
        };
        if (bulletWebViewClient instanceof C0W89) {
            listMutableListOf2 = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C0W89) bulletWebViewClient).b);
        } else {
            listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(bulletWebViewClient);
        }
        listMutableListOf2.add(bulletWebViewClient2);
        rifleLoaderBuilder.LJFF = new C0W89(listMutableListOf2);
        BaseLynxClientDelegate baseLynxClientDelegate = rifleLoaderBuilder.LJII;
        BaseLynxClientDelegate baseLynxClientDelegate2 = new BaseLynxClientDelegate(contextProviderFactory) { // from class: X.0q9G
            public final ContextProviderFactory a;

            {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "providerFactory");
                this.a = contextProviderFactory;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    c1543060q9F.LIZIZ("lynxfinish");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                C1543060q9F c1543060q9F;
                if (jSONObject != null && (c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class)) != null) {
                    c1543060q9F.LJIIIZ = jSONObject;
                    C1543110q9K.LIZIZ(c1543060q9F);
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str3) {
                long j2;
                this.a.provideInstance(C1543060q9F.class);
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    j2 = c1543060q9F.LIZIZ;
                } else {
                    j2 = 0;
                }
                C2018507oi.LIZIZ(j2, Long.valueOf(System.currentTimeMillis()), "open_time");
                C1543060q9F c1543060q9F2 = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F2 != null) {
                    c1543060q9F2.LIZIZ("lynxstart");
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                int code;
                String msg;
                C1543060q9F c1543060q9F = (C1543060q9F) this.a.provideInstance(C1543060q9F.class);
                if (c1543060q9F != null) {
                    List<Integer> list = c1543060q9F.LJIIJJI;
                    if (lynxError != null) {
                        code = lynxError.getCode();
                    } else {
                        code = -1;
                    }
                    ((ArrayList) list).add(Integer.valueOf(code));
                    List<String> list2 = c1543060q9F.LJIIL;
                    if (lynxError == null || (msg = lynxError.getMsg()) == null) {
                        msg = "";
                    }
                    ((ArrayList) list2).add(msg);
                }
            }
        };
        if (baseLynxClientDelegate instanceof C1548000qHD) {
            listMutableListOf3 = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1548000qHD) baseLynxClientDelegate).a);
        } else {
            listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(baseLynxClientDelegate);
        }
        listMutableListOf3.add(baseLynxClientDelegate2);
        rifleLoaderBuilder.lynxClientDelegate(new C1548000qHD(listMutableListOf3));
    }
}
