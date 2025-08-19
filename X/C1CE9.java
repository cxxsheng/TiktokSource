package X;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: X.1CE9, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CE9 extends C1CEB implements View.OnClickListener {
    public final SearchView k;
    public final SearchableInfo l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f4627m;
    public final WeakHashMap<String, Drawable.ConstantState> n;
    public final int o;
    public int p;
    public ColorStateList q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f4628t;
    public int u;
    public int v;
    public int w;

    public static int LJFF(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-970257215);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        Bundle extras;
        super.notifyDataSetChanged();
        Cursor cursor = this.c;
        if (cursor != null && (extras = cursor.getExtras()) != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        Bundle extras;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.c;
        if (cursor != null && (extras = cursor.getExtras()) != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // X.C1CEC
    public final View LJ(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.j, this.h, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(new C1CEA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate));
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ax)).setImageResource(this.o);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJI(this, view);
        } else {
            OperateMonitor.onClick(view, C1CE9.class.getName());
            LJI(this, view);
        }
    }

    @Override // X.C1CEC
    public final void LIZJ(Cursor cursor) {
        try {
            super.LIZJ(cursor);
            if (cursor != null) {
                this.r = LJFF(cursor, "suggest_text_1");
                this.s = LJFF(cursor, "suggest_text_2");
                this.f4628t = LJFF(cursor, "suggest_text_2_url");
                this.u = LJFF(cursor, "suggest_icon_1");
                this.v = LJFF(cursor, "suggest_icon_2");
                this.w = LJFF(cursor, "suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // X.C1CEC
    public final CharSequence LIZLLL(Cursor cursor) {
        String strLJII;
        String strLJII2;
        if (cursor == null) {
            return null;
        }
        String strLJII3 = LJII(cursor, "suggest_intent_query");
        if (strLJII3 != null) {
            return strLJII3;
        }
        if (this.l.shouldRewriteQueryFromData() && (strLJII2 = LJII(cursor, "suggest_intent_data")) != null) {
            return strLJII2;
        }
        if (!this.l.shouldRewriteQueryFromText() || (strLJII = LJII(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strLJII;
    }

    public final Drawable LJIIIIZZ(Uri uri) throws PackageManager.NameNotFoundException, NumberFormatException, FileNotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f4627m.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Single path segment is not a resource ID: ");
                            sb.append(uri);
                            throw new FileNotFoundException(StringBuilderCache.release(sb));
                        }
                    } else if (size == 2) {
                        iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("More than two path segments: ");
                        sb2.append(uri);
                        throw new FileNotFoundException(StringBuilderCache.release(sb2));
                    }
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                        return resourcesForApplication.getDrawable(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("No resource found for: ");
                    sb3.append(uri);
                    throw new FileNotFoundException(StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("No path: ");
                sb4.append(uri);
                throw new FileNotFoundException(StringBuilderCache.release(sb4));
            } catch (PackageManager.NameNotFoundException unused2) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("No package found for authority: ");
                sb5.append(uri);
                throw new FileNotFoundException(StringBuilderCache.release(sb5));
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("No authority: ");
        sb6.append(uri);
        throw new FileNotFoundException(StringBuilderCache.release(sb6));
    }

    public final Drawable LJIIIZ(String str) throws NumberFormatException, IOException {
        Drawable drawableNewDrawable;
        Drawable drawableNewDrawable2;
        Drawable drawableLJIIIIZZ = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i = Integer.parseInt(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("android.resource://");
                sb.append(this.f4627m.getPackageName());
                sb.append("/");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                Drawable.ConstantState constantState = this.n.get(strRelease);
                if (constantState != null) {
                    drawableNewDrawable2 = constantState.newDrawable();
                } else {
                    drawableNewDrawable2 = null;
                }
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Drawable drawable = ContextCompat.getDrawable(this.f4627m, i);
                if (drawable != null) {
                    this.n.put(strRelease, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = this.n.get(str);
                if (constantState2 == null) {
                    drawableNewDrawable = null;
                } else {
                    drawableNewDrawable = constantState2.newDrawable();
                }
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableLJIIIIZZ = LJIIIIZZ(uri);
                        } catch (Resources.NotFoundException unused3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Resource does not exist: ");
                            sb2.append(uri);
                            throw new FileNotFoundException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.f4627m.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                drawableLJIIIIZZ = Drawable.createFromStream(inputStreamOpenInputStream, null);
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (IOException unused4) {
                                }
                                throw th;
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Failed to open ");
                            sb3.append(uri);
                            throw new FileNotFoundException(StringBuilderCache.release(sb3));
                        }
                    }
                } catch (FileNotFoundException | IOException unused5) {
                }
                if (drawableLJIIIIZZ != null) {
                    this.n.put(str, drawableLJIIIIZZ.getConstantState());
                }
            }
        }
        return drawableLJIIIIZZ;
    }

    public static void LJI(C1CE9 c1ce9, View view) {
        c1ce9.getClass();
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            c1ce9.k.LJII((CharSequence) tag);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1ce9.toString());
                sb.append(',');
                sb.append(view.getClass().getSimpleName());
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJII(android.database.Cursor r10, java.lang.String r11) {
        /*
            r2 = 104503(0x19837, float:1.4644E-40)
            r7 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
            if (r0 != 0) goto L69
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
            if (r0 != 0) goto L69
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = 1929980010(0x7309286a, float:1.0866766E31)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L58
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
        L53:
            r1 = -1
            r0 = 0
            if (r2 == r1) goto L72
            goto L6e
        L58:
            int r2 = r7.getColumnIndex(r11)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L53
        L69:
            int r2 = r7.getColumnIndex(r11)
            goto L53
        L6e:
            java.lang.String r0 = r7.getString(r2)     // Catch: java.lang.Exception -> L72
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CE9.LJII(android.database.Cursor, java.lang.String):java.lang.String");
    }

    public final Cursor LJIIJ(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.f4627m.getContentResolver(), builderFragment.build(), null, suggestSelection, strArr, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e8  */
    @Override // X.C1CEC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.View r25, android.database.Cursor r26) throws android.content.pm.PackageManager.NameNotFoundException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CE9.LIZIZ(android.view.View, android.database.Cursor):void");
    }

    @Override // X.C1CEC, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View viewLJ = LJ(viewGroup);
            ((C1CEA) viewLJ.getTag()).LIZ.setText(e.toString());
            return viewLJ;
        }
    }

    @Override // X.C1CEC, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) throws Throwable {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.j, this.i, viewGroup, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                ((C1CEA) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getTag()).LIZ.setText(e.toString());
            }
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    public C1CE9(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout());
        this.p = 1;
        this.r = -1;
        this.s = -1;
        this.f4628t = -1;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.k = searchView;
        this.l = searchableInfo;
        this.o = searchView.getSuggestionCommitIconResId();
        this.f4627m = context;
        this.n = weakHashMap;
    }
}
