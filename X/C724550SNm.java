package X;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ss.ugc.android.editor.base.functions.FuncBarSettingsModel;
import com.ss.ugc.android.editor.base.functions.FunctionItemModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724550SNm {
    public static FuncBarSettingsModel LIZ;
    public static final Gson LIZIZ = new Gson();

    public static ArrayList LIZ(List source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        Iterator it = source.iterator();
        while (it.hasNext()) {
            C724500SNh c724500SNh = (C724500SNh) it.next();
            FuncBarSettingsModel funcBarSettingsModel = LIZ;
            if (funcBarSettingsModel != null) {
                Intrinsics.checkNotNull(funcBarSettingsModel);
                if (funcBarSettingsModel.getFunctionItemTree() != null) {
                    FuncBarSettingsModel funcBarSettingsModel2 = LIZ;
                    Intrinsics.checkNotNull(funcBarSettingsModel2);
                    if (funcBarSettingsModel2.isSettingsEnable()) {
                        String str = c724500SNh.LIZLLL;
                        FuncBarSettingsModel funcBarSettingsModel3 = LIZ;
                        Intrinsics.checkNotNull(funcBarSettingsModel3);
                        FunctionItemModel functionItemTree = funcBarSettingsModel3.getFunctionItemTree();
                        Intrinsics.checkNotNull(functionItemTree);
                        LinkedList linkedList = new LinkedList();
                        linkedList.offer(functionItemTree);
                        while (true) {
                            String type = null;
                            if (!(!linkedList.isEmpty())) {
                                break;
                            }
                            FunctionItemModel functionItemModel = (FunctionItemModel) linkedList.poll();
                            if (functionItemModel != null) {
                                type = functionItemModel.getType();
                            }
                            if (TextUtils.equals(str, type)) {
                                if (functionItemModel != null) {
                                    int enableStrategy = functionItemModel.getEnableStrategy();
                                    if (enableStrategy != 1) {
                                        if (enableStrategy == 2) {
                                            c724500SNh.LJFF = false;
                                        }
                                    }
                                }
                            } else if (functionItemModel != null) {
                                List<FunctionItemModel> children = functionItemModel.getChildren();
                                if (children != null) {
                                    Iterator<FunctionItemModel> it2 = children.iterator();
                                    while (it2.hasNext()) {
                                        linkedList.offer(it2.next());
                                    }
                                }
                                List<FunctionItemModel> editModeList = functionItemModel.getEditModeList();
                                if (editModeList != null) {
                                    Iterator<FunctionItemModel> it3 = editModeList.iterator();
                                    while (it3.hasNext()) {
                                        linkedList.offer(it3.next());
                                    }
                                }
                            }
                        }
                    }
                }
            }
            arrayList.add(c724500SNh);
        }
        return arrayList;
    }
}
