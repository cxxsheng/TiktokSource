package X;

import android.app.LoaderManager;
import android.content.Context;
import android.content.CursorLoader;
import android.content.Loader;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.MediaStore;
import com.minigame.merge.miniapp.chooser.PickerActivity;
import com.minigame.merge.miniapp.entity.Folder;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0wN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782310wN8 extends C1782340wNB implements LoaderManager.LoaderCallbacks {
    public final String[] LIZ = {"_data", "_display_name", "date_added", "media_type", "_size", "_id", "parent"};
    public final Context LIZIZ;
    public final InterfaceC1782100wMn LIZJ;

    @Override // android.app.LoaderManager.LoaderCallbacks
    public final void onLoaderReset(Loader loader) {
    }

    public C1782310wN8(PickerActivity pickerActivity, PickerActivity pickerActivity2) {
        this.LIZIZ = pickerActivity;
        this.LIZJ = pickerActivity2;
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public final Loader onCreateLoader(int i, Bundle bundle) {
        return new CursorLoader(this.LIZIZ, MediaStore.Files.getContentUri("external"), this.LIZ, "media_type=1 OR media_type=3", null, "date_added DESC");
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public final void onLoadFinished(Loader loader, Object obj) {
        ArrayList<Folder> arrayList = new ArrayList<>();
        Folder folder = new Folder(this.LIZIZ.getResources().getString(R.string.__res_0x7f115935));
        arrayList.add(folder);
        Folder folder2 = new Folder(this.LIZIZ.getResources().getString(R.string.__res_0x7f115b3d));
        arrayList.add(folder2);
        Cursor cursor = (Cursor) obj;
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
                long j = cursor.getLong(cursor.getColumnIndexOrThrow("date_added"));
                int i = cursor.getInt(cursor.getColumnIndexOrThrow("media_type"));
                long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("_size"));
                int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                if (j2 >= 1 && new File(string).exists()) {
                    String str = string.split("/")[r1.length - 2];
                    MediaEntity mediaEntity = new MediaEntity(string, string2, j, i, j2, i2, str);
                    folder.LIZ(mediaEntity);
                    if (i == 3) {
                        folder2.LIZ(mediaEntity);
                    }
                    int iLIZ = C1782340wNB.LIZ(arrayList, str);
                    if (iLIZ != -1) {
                        arrayList.get(iLIZ).LIZ(mediaEntity);
                    } else {
                        Folder folder3 = new Folder(str);
                        folder3.LIZ(mediaEntity);
                        arrayList.add(folder3);
                    }
                }
            }
            cursor.close();
        }
        ((PickerActivity) this.LIZJ).X3(arrayList);
    }
}
